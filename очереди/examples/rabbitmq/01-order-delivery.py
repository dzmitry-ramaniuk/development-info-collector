"""Две доставки одного события и один подтверждённый резерв товара."""

from contextlib import closing
import json
from pathlib import Path
import sqlite3
from tempfile import TemporaryDirectory
import time
from uuid import uuid4

import pika


def receive(channel, queue):
    deadline = time.monotonic() + 10
    while time.monotonic() < deadline:
        delivery, properties, body = channel.basic_get(queue, auto_ack=False)
        if delivery is not None:
            return delivery, properties.message_id, json.loads(body)
        time.sleep(0.1)
    raise RuntimeError("За 10 секунд очередь не выдала ожидаемое событие")


def reserve(db, event_id, order):
    with db:
        cursor = db.execute(
            "INSERT INTO reservations(event_id, order_id) VALUES (?, ?) "
            "ON CONFLICT(event_id) DO NOTHING",
            (event_id, order["order_id"]),
        )
    return cursor.rowcount == 1


def demonstrate(connection, db):
    # Каждый запуск создаёт собственный exchange и очередь.
    run_id = uuid4().hex
    exchange = f"orders.{run_id}"
    queue = f"warehouse.{run_id}"
    publisher = connection.channel()
    publisher.exchange_declare(exchange, exchange_type="direct", durable=True)
    publisher.queue_declare(queue, durable=True, arguments={"x-queue-type": "classic"})
    publisher.queue_bind(queue, exchange, routing_key="order.created")
    try:
        publisher.confirm_delivery()
        order = {"order_id": "ORD-42"}
        event_id = str(uuid4())
        properties = pika.BasicProperties(
            message_id=event_id, content_type="application/json", delivery_mode=2
        )

        def publish(routing_key):
            publisher.basic_publish(
                exchange=exchange, routing_key=routing_key, body=json.dumps(order),
                properties=properties, mandatory=True,
            )

        try:
            publish("order.typo")
        except pika.exceptions.UnroutableError:
            print("1. Ошибка маршрута: заказ возвращён издателю")
        else:
            raise AssertionError("Сообщение без подходящей привязки должно вернуться")

        publish("order.created")
        print("2. Брокер подтвердил публикацию. Потребитель ещё не запущен")

        first = connection.channel()
        delivery, received_id, received_order = receive(first, queue)
        if received_id != event_id or received_order != order:
            raise AssertionError("Ожидалось исходное событие заказа")
        if not reserve(db, received_id, received_order):
            raise AssertionError("Первая доставка должна создать резерв")
        first.close()  # Потеря канала после commit, до basic.ack.
        print("3. Резерв записан. Первый канал закрылся до ack")

        second = connection.channel()
        delivery, received_id, received_order = receive(second, queue)
        if not delivery.redelivered or received_id != event_id or received_order != order:
            raise AssertionError("Ожидалась повторная доставка того же события")
        if reserve(db, received_id, received_order):
            raise AssertionError("Повторная доставка создала второй резерв")
        second.basic_ack(delivery.delivery_tag)
        # Синхронный RPC на том же канале следует за ack.
        if second.queue_declare(queue, passive=True).method.message_count != 0:
            raise AssertionError("В очереди остались готовые сообщения")
        second.close()
        if db.execute("SELECT COUNT(*) FROM reservations").fetchone()[0] != 1:
            raise AssertionError("Ожидался ровно один резерв")
        print("4. Повторная доставка подтверждена. В БД ровно один резерв")
    finally:
        publisher.queue_delete(queue)
        publisher.exchange_delete(exchange)


if __name__ == "__main__":
    params = pika.ConnectionParameters(
        host="127.0.0.1", port=15679, credentials=pika.PlainCredentials("lab", "lab"),
        connection_attempts=30, retry_delay=1, blocked_connection_timeout=10,
    )
    with TemporaryDirectory() as tmp, closing(sqlite3.connect(Path(tmp) / "orders.db")) as db:
        db.execute("CREATE TABLE reservations(event_id TEXT PRIMARY KEY, order_id TEXT NOT NULL)")
        with closing(pika.BlockingConnection(params)) as connection:
            demonstrate(connection, db)
