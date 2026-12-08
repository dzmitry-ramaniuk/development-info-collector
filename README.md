---
permalink: /
---

# Development Info Collector

Структурированная коллекция учебных материалов на русском языке по различным технологиям разработки. Это рабочая тетрадь для изучения Java, баз данных, систем очередей и тестирования, предназначенная для подготовки к техническим собеседованиям и систематизации знаний.

## 📚 Содержание

Полный каталог учебных страниц сгруппирован по разделам. Обзорная страница каждого раздела указана в его заголовке.

1. **[Java](java/README.html)**
   - [Java Core: структура материала](java/01-java-core.html)
   - [Multithreading: структура материала](java/02-multithreading.html)
   - [Spring Platform Overview](java/03-spring.html)
   - [Hibernate и JPA](java/04-hibernate.html)
   - [Эволюция версий Java: что добавлялось в каждом релизе](java/05-java-versions.html)
   - [Тюнинг и мониторинг JVM](java/06-jvm-tuning-monitoring.html)
   - **[Java Core](java/java-core/README.html)**
     - [Виртуальная машина и платформа Java](java/java-core/01-jvm-runtime.html)
     - [Управление памятью и сборка мусора](java/java-core/02-memory-management.html)
     - [Основы языка и синтаксис](java/java-core/03-language-basics.html)
     - [Объектно-ориентированное программирование в Java](java/java-core/04-oop-design.html)
     - [Коллекции](java/java-core/05-collections.html)
     - [Работа с данными и ввод/вывод](java/java-core/06-data-io.html)
     - [Функциональные возможности и современные фичи Java](java/java-core/07-functional-modern-java.html)
     - [Алгоритмическая сложность и анализ производительности](java/java-core/08-algorithms-complexity.html)
     - [Stream API](java/java-core/09-stream-api.html)
     - [Типы ссылок в Java](java/java-core/10-reference-types.html)
     - [Обобщения (Generics)](java/java-core/11-generics.html)
   - **[Multithreading](java/multithreading/README.html)**
     - [Java Memory Model и гарантии видимости](java/multithreading/01-jmm-visibility.html)
     - [Управление потоками и пулами](java/multithreading/02-thread-pools.html)
     - [Асинхронные вычисления и координация](java/multithreading/03-async-coordination.html)
     - [Синхронизаторы и конкурентные структуры данных](java/multithreading/04-synchronizers.html)
     - [Потоковое локальное состояние и неизменяемость](java/multithreading/05-threadlocal-immutability.html)
     - [Диагностика и устранение проблем](java/multithreading/06-diagnostics-problems.html)
     - [Шаблоны и практические приёмы](java/multithreading/07-patterns.html)
     - [Практические упражнения](java/multithreading/08-exercises.html)
     - [Вопросы на собеседовании](java/multithreading/09-interview-questions.html)
     - [Synchronized в Java: теория и практика](java/multithreading/10-synchronized.html)
   - **[Spring Framework](java/spring/README.html)**
     - [Spring Core](java/spring/01-spring-core.html)
     - [Spring Boot](java/spring/02-spring-boot.html)
     - [Spring Data](java/spring/03-spring-data.html)
     - [Spring Integration](java/spring/04-spring-integration.html)
     - [Проксирование бинов в Spring](java/spring/05-spring-proxying.html)
     - [Реактивное программирование в Java](java/spring/06-reactive-programming.html)
     - [Spring Security](java/spring/07-spring-security.html)
     - [Spring MVC: путь HTTP-запроса](java/spring/08-spring-mvc.html)

1. **[Базы данных](базы%20данных/README.html)**
   - [Реляционная модель и нормализация](базы%20данных/01-реляционная-модель-и-нормализация.html)
   - [Практический SQL](базы%20данных/02-практический-sql.html)
   - [Миграции схемы без простоя](базы%20данных/03-миграции-схемы.html)
   - **[PostgreSQL](базы%20данных/postgresql/README.html)**
     - [Архитектура и внутреннее устройство PostgreSQL](базы%20данных/postgresql/01-architecture.html)
     - [Типы данных и моделирование в PostgreSQL](базы%20данных/postgresql/02-data-types.html)
     - [Индексация и доступ к данным в PostgreSQL](базы%20данных/postgresql/03-indexing.html)
     - [Запросы, планы выполнения и статистика PostgreSQL](базы%20данных/postgresql/04-query-performance.html)
     - [Транзакции и конкурентный доступ в PostgreSQL](базы%20данных/postgresql/05-transactions.html)
     - [Эксплуатация, резервное копирование и масштабирование PostgreSQL](базы%20данных/postgresql/06-operations.html)
     - [Вопросы и ответы для собеседований по PostgreSQL](базы%20данных/postgresql/07-interview.html)
     - [Шпаргалка по `psql` и полезным командам PostgreSQL](базы%20данных/postgresql/08-psql-cheatsheet.html)
     - [Партиционирование и шардинг в PostgreSQL](базы%20данных/postgresql/09-partitioning-sharding.html)
     - [Оптимизация запросов и планы выполнения в PostgreSQL](базы%20данных/postgresql/10-query-optimization-execution-plans.html)
   - **[Redis](базы%20данных/redis/README.html)**
     - [Redis: основы и структуры данных](базы%20данных/redis/01-основы-и-структуры-данных.html)
     - [Redis: кэширование](базы%20данных/redis/02-кэширование.html)
     - [Redis: надёжность и эксплуатация](базы%20данных/redis/03-надежность-и-эксплуатация.html)
     - [Redis: интеграция с Java и Spring](базы%20данных/redis/04-java-и-spring.html)

1. **[Очереди сообщений и потоковая обработка данных](очереди/README.html)**
   - [RabbitMQ: публикация заказа, подтверждения и повторная доставка](очереди/01-rabbitmq-заказы.html)
   - **[Apache ActiveMQ](очереди/activemq/README.html)**
     - [Основы и архитектура Apache ActiveMQ](очереди/activemq/01-основы-и-архитектура.html)
   - **[Apache Kafka](очереди/кафка/README.html)**
     - [Принципы и архитектура Apache Kafka](очереди/кафка/01-принципы-и-архитектура.html)
     - [Типовые проблемы и риски](очереди/кафка/02-проблемы-и-риски.html)
     - [Ключевые механизмы Kafka](очереди/кафка/03-ключевые-механизмы.html)
     - [Приёмы эффективной работы](очереди/кафка/04-приемы-работы.html)
     - [Вопросы и ответы](очереди/кафка/05-вопросы-и-ответы.html)
     - [Kafka Streams](очереди/кафка/06-kafka-streams.html)
     - [Kafka Connect](очереди/кафка/07-kafka-connect.html)
     - [Schema Registry и управление схемами](очереди/кафка/08-schema-registry.html)
     - [Безопасность и мониторинг Kafka](очереди/кафка/09-безопасность-мониторинг.html)
     - [Эксплуатация Apache Kafka 4.0.0 в production](очереди/кафка/10-эксплуатация-production.html)

1. **[Тестирование](тестирование/README.html)**
   - [JUnit — фреймворк модульного тестирования для Java](тестирование/01-junit.html)
   - [Testcontainers — интеграционное тестирование с Docker-контейнерами](тестирование/02-testcontainers.html)
   - [Mockito — фреймворк для создания тестовых двойников](тестирование/03-mockito.html)
   - [Spring Boot Test — тестирование Spring-приложений](тестирование/04-spring-boot-test.html)
   - [Лучшие практики и типичные ошибки в тестировании](тестирование/05-best-practices.html)
   - [Интервью-гайд по тестированию — вопросы и ответы](тестирование/06-interview-guide.html)
   - [Контрактное тестирование](тестирование/07-contract-testing.html)
   - [API- и E2E-тестирование](тестирование/08-api-e2e-testing.html)
   - [Нагрузочное и performance-тестирование](тестирование/09-performance-testing.html)
   - [Security testing](тестирование/10-security-testing.html)
   - [Миграция интеграционного теста Redis на Spring Boot 4](тестирование/11-test-stack-migration.html)

1. **[Docker](docker/README.html)**
   - [Основы контейнеров](docker/01-основы-контейнеров.html)
   - [Dockerfile и сборка образов](docker/02-dockerfile-и-сборка-образов.html)
   - [Docker Compose: сети и хранилища](docker/03-compose-сети-и-хранилища.html)
   - [Безопасность и production practices](docker/04-безопасность-и-production-practices.html)

1. **[Kubernetes](kubernetes/README.html)**
   - [Основы Kubernetes](kubernetes/01-основы-kubernetes.html)
   - [Архитектура и компоненты Kubernetes](kubernetes/02-архитектура-компоненты.html)
   - [Развёртывание и сервисы в Kubernetes](kubernetes/03-деплоймент-сервисы.html)
   - [Конфигурация и секреты в Kubernetes](kubernetes/04-конфигурация-секреты.html)
   - [Мониторинг и логирование в Kubernetes](kubernetes/05-мониторинг-логирование.html)
   - [Безопасность и политики Kubernetes](kubernetes/06-безопасность-и-политики.html)
   - [Scheduling, ресурсы и autoscaling в Kubernetes](kubernetes/07-scheduling-и-autoscaling.html)
   - [Доставка приложений в Kubernetes](kubernetes/08-доставка-приложений.html)
   - [Troubleshooting и disaster recovery Kubernetes](kubernetes/09-troubleshooting-и-disaster-recovery.html)

1. **[AWS](aws/README.html)**
   - [Основы AWS для разработчика](aws/01-основы-aws.html)
   - [EC2: виртуальные машины и эксплуатация](aws/02-ec2.html)
   - [VPC: сеть, подсети, маршрутизация и безопасность](aws/03-vpc.html)
   - [Lambda: serverless-функции и современные паттерны](aws/04-lambda.html)
   - [S3: consistency, безопасность и жизненный цикл данных](aws/05-s3.html)
   - [DynamoDB: моделирование данных и масштабирование](aws/06-dynamodb.html)
   - [SQS: очереди, ретраи, DLQ и идемпотентность](aws/07-sqs.html)
   - [SNS: pub/sub, fan-out и гарантии доставки](aws/08-sns.html)
   - [EventBridge: маршрутизация событий, ретраи и DLQ](aws/09-eventbridge.html)
   - [Cognito: аутентификация, user pools и federation](aws/10-cognito.html)
   - [Практика DynamoDB: conditional write, проверка и очистка](aws/11-практика-dynamodb.html)

1. **[CI/CD](ci-cd/README.html)**
   - [Git workflow и code review](ci-cd/01-git-и-code-review.html)
   - [Построение CI pipeline](ci-cd/02-построение-ci-pipeline.html)
   - [Артефакты и promotion между средами](ci-cd/03-артефакты-и-promotion.html)
   - [Релизы и deployment strategies](ci-cd/04-релизы-и-deployment-strategies.html)

1. **[Паттерны проектирования](паттерны%20проектирования/README.html)**
   - **[Поведенческие паттерны](паттерны%20проектирования/поведенческие/README.html)**
     - [Chain of Responsibility (Цепочка обязанностей)](паттерны%20проектирования/поведенческие/01-chain-of-responsibility.html)
     - [Command (Команда)](паттерны%20проектирования/поведенческие/02-command.html)
     - [Iterator (Итератор)](паттерны%20проектирования/поведенческие/03-iterator.html)
     - [Mediator (Посредник)](паттерны%20проектирования/поведенческие/04-mediator.html)
     - [Memento (Хранитель)](паттерны%20проектирования/поведенческие/05-memento.html)
     - [Observer (Наблюдатель)](паттерны%20проектирования/поведенческие/06-observer.html)
     - [State (Состояние)](паттерны%20проектирования/поведенческие/07-state.html)
     - [Strategy (Стратегия)](паттерны%20проектирования/поведенческие/08-strategy.html)
     - [Template Method (Шаблонный метод)](паттерны%20проектирования/поведенческие/09-template-method.html)
     - [Visitor (Посетитель)](паттерны%20проектирования/поведенческие/10-visitor.html)
   - **[Порождающие паттерны](паттерны%20проектирования/порождающие/README.html)**
     - [Singleton (Одиночка)](паттерны%20проектирования/порождающие/01-singleton.html)
     - [Factory Method (Фабричный метод)](паттерны%20проектирования/порождающие/02-factory-method.html)
     - [Abstract Factory (Абстрактная фабрика)](паттерны%20проектирования/порождающие/03-abstract-factory.html)
     - [Builder (Строитель)](паттерны%20проектирования/порождающие/04-builder.html)
     - [Prototype (Прототип)](паттерны%20проектирования/порождающие/05-prototype.html)
   - **[Структурные паттерны](паттерны%20проектирования/структурные/README.html)**
     - [Adapter (Адаптер)](паттерны%20проектирования/структурные/01-adapter.html)
     - [Bridge (Мост)](паттерны%20проектирования/структурные/02-bridge.html)
     - [Composite (Компоновщик)](паттерны%20проектирования/структурные/03-composite.html)
     - [Decorator (Декоратор)](паттерны%20проектирования/структурные/04-decorator.html)
     - [Facade (Фасад)](паттерны%20проектирования/структурные/05-facade.html)
     - [Flyweight (Приспособленец, Легковес)](паттерны%20проектирования/структурные/06-flyweight.html)
     - [Proxy (Заместитель)](паттерны%20проектирования/структурные/07-proxy.html)

1. **[AI-агенты и инструменты разработчика](ai-агенты/README.html)**
   - [Работа с агентами: скиллы, MCP, CLI и сравнение продуктов](ai-агенты/01-работа-с-агентами-скиллы-mcp-cli-и-сравнение.html)

1. **[System Design](system%20design/README.html)**
   - [Основы и архитектурные компромиссы](system%20design/01-основы-и-архитектурные-компромиссы.html)
   - [Сетевое взаимодействие и API](system%20design/02-сетевое-взаимодействие-и-api.html)
   - [Хранение данных и выбор базы](system%20design/03-хранение-данных-и-выбор-базы.html)
   - [Кэширование](system%20design/04-кэширование.html)
   - [Асинхронность и событийные системы](system%20design/05-асинхронность-и-событийные-системы.html)
   - [Масштабирование, надёжность и отказоустойчивость](system%20design/06-масштабирование-надежность-и-отказоустойчивость.html)
   - [Микросервисы, границы и декомпозиция](system%20design/07-микросервисы-границы-и-декомпозиция.html)
   - [Наблюдаемость, безопасность и эксплуатация](system%20design/08-наблюдаемость-безопасность-и-эксплуатация.html)
   - [Разбор популярных задач и подготовка к интервью](system%20design/09-разбор-популярных-задач-и-подготовка-к-интервью.html)
   - [Multi-region и geo-distributed системы](system%20design/10-multi-region-и-geo-distributed-системы.html)
   - [CDC, event sourcing и materialized views](system%20design/11-cdc-event-sourcing-и-materialized-views.html)
   - [Эволюция системы и миграции без простоя](system%20design/12-эволюция-системы-и-миграции-без-простоя.html)
   - [Consensus и распределённая координация](system%20design/13-consensus-и-распределенная-координация.html)
   - [Метрики: подходы, инструменты и стек для Java](system%20design/14-метрики-стек-и-подходы.html)

1. **[Практикумы по проектированию backend-систем](практикумы/README.html)**
   - [Практикум: синхронный CRUD-сервис каталога](практикумы/01-синхронный-crud-сервис.html)
   - [Практикум: event-driven обработка заказов](практикумы/02-event-driven-обработка-заказов.html)
   - [Практикум: высоконагруженный сервис уведомлений](практикумы/03-высоконагруженный-сервис-уведомлений.html)

1. **Запускаемые примеры и инструкции**
   - [Java Core: контрпримеры и проверки](examples/java-core/README.html)
   - [Многопоточность: CAS, shutdown и cancellation](examples/java-concurrency/README.html)
   - [Spring Security: настоящие Bearer JWT и отрицательные сценарии](examples/spring-security/README.html)
   - [Проверенный JAR → Docker image → digest](examples/infra/01-ci-package/README.html)
   - [DynamoDB Local и условная запись](examples/infra/02-dynamodb/README.html)
   - [Prometheus: правила и тестовые временные ряды](examples/infra/03-observability/README.html)
   - [PostgreSQL: ограничения партиций и стабильная маршрутизация](базы%20данных/postgresql/examples/README.html)
   - [Kafka Streams: окна, late events и Avro compatibility](очереди/кафка/examples/streams/README.html)
   - [ActiveMQ Classic: rollback, redelivery и DLQ](очереди/activemq/examples/acknowledgement/README.html)

## Проверка примеров

Из корня репозитория выполните:

```bash
python3 scripts/check-markdown.py
python3 scripts/check-java-examples.py
mvn -f examples/testing/pom.xml test
mvn -f examples/spring-security/pom.xml test
```

Для Java-проверок нужен полный JDK 17+; репозиторный workflow использует JDK 21. Первая команда проверяет внутренние ссылки, оглавления и HTML-адреса. Вторая собирает и запускает полные Java-блоки с маркером `runnable` прямо из учебных страниц. Maven-проекты проверяют Mockito/Avro и реальный Bearer authentication pipeline. Проверки контейнеров выполняются отдельно: `mvn -f examples/testing/pom.xml -Pcontainers verify` требует доступного Docker daemon и registry. Условия запуска других примеров указаны в их инструкциях выше.

Материалы организованы в тематические разделы:

## Обзор разделов

### [Java](java/README.html) ☕

Комплексные материалы по языку Java и экосистеме:
  - **[Java Core](java/java-core/README.html)** — основы платформы, JVM, память, коллекции, Stream API
  - **[Многопоточность](java/multithreading/README.html)** — Java Memory Model, пулы потоков, синхронизация, конкурентные структуры
  - **[Spring Framework](java/spring/README.html)** — IoC/DI, Spring Boot, Spring Data, реактивное программирование
  - **[Hibernate и JPA](java/04-hibernate.html)** — ORM, маппинг сущностей, кеширование, оптимизация
  - **[Эволюция версий Java](java/05-java-versions.html)** — что добавлялось в релизах Java вплоть до JDK 25 (проверено 4 августа 2026 года), LTS и рекомендации по апгрейду
  - **[Тюнинг и мониторинг JVM](java/06-jvm-tuning-monitoring.html)** — GC-метрики, настройка памяти, диагностика и эксплуатация JVM в production

→ [Перейти к материалам по Java](java/README.html)

### [Базы данных](базы%20данных/README.html) 🗄️

Материалы по СУБД, проектированию и оптимизации:
  - **[PostgreSQL](базы%20данных/postgresql/README.html)** — архитектура, индексы, транзакции, производительность, партиционирование
  - **[Реляционная модель и нормализация](базы%20данных/01-реляционная-модель-и-нормализация.html)** — ключи, 1NF–BCNF и моделирование связей
  - **[Практический SQL](базы%20данных/02-практический-sql.html)** — JOIN, CTE, окна, агрегаты и `NULL`
  - **[Миграции схемы](базы%20данных/03-миграции-схемы.html)** — Flyway/Liquibase, expand/contract и backfill; продолжение в [zero-downtime эволюции](system%20design/12-эволюция-системы-и-миграции-без-простоя.html)
  - Связь реляционной модели с **[Hibernate/JPA](java/04-hibernate.html)**

→ [Перейти к материалам по базам данных](базы%20данных/README.html)

### [Очереди](очереди/README.html) 📨

Системы обмена сообщениями и потоковая обработка данных:
  - **[Apache Kafka](очереди/кафка/README.html)** — распределённая платформа потоковой обработки
    - Основы: архитектура, партиции, consumer groups
    - Kafka Streams — потоковая обработка данных
    - Kafka Connect — интеграция с внешними системами
    - Schema Registry — управление схемами
    - Безопасность, мониторинг и эксплуатация
  - **[Apache ActiveMQ](очереди/activemq/README.html)** — брокер сообщений с поддержкой JMS

→ [Перейти к материалам по очередям](очереди/README.html)

### [Тестирование](тестирование/README.html) 🧪

Практики обеспечения качества и инструменты тестирования:
  - **JUnit 5** — модульное тестирование
  - **Mockito** — создание тестовых двойников
  - **Testcontainers** — интеграционное тестирование с Docker
  - **Spring Boot Test** — тестирование Spring-приложений
  - **[Контрактное тестирование](тестирование/07-contract-testing.html)** — CDC и совместимость схем
  - **[API и E2E](тестирование/08-api-e2e-testing.html)** — HTTP-контракт, негативные сценарии и сквозные journeys
  - **[Performance testing](тестирование/09-performance-testing.html)** — workload, latency, throughput и saturation
  - **[Security testing](тестирование/10-security-testing.html)** — SCA, SAST/DAST, access control и OWASP API risks
  - Best practices и подготовка к собеседованиям

→ [Перейти к материалам по тестированию](тестирование/README.html)

### [Docker](docker/README.html) 🐳

Контейнеризация приложений от базовых механизмов до безопасной эксплуатации:
  - **[Основы контейнеров](docker/01-основы-контейнеров.html)** — image/container, namespaces, cgroups и OCI Registry
  - **[Dockerfile и сборка](docker/02-dockerfile-и-сборка-образов.html)** — layers, cache, multi-stage и Spring Boot
  - **[Compose, сети и хранилища](docker/03-compose-сети-и-хранилища.html)** — PostgreSQL, Redis, volumes и health checks
  - **[Безопасность и production](docker/04-безопасность-и-production-practices.html)** — SBOM, scanning, secrets и resource limits

→ [Перейти к материалам по Docker](docker/README.html)

### [Kubernetes](kubernetes/README.html) ☸️

Система оркестрации контейнеров для автоматизации развёртывания и управления приложениями:
  - **[Основы Kubernetes](kubernetes/01-основы-kubernetes.html)** — концепции, архитектура, установка, первые шаги
  - **[Архитектура и компоненты](kubernetes/02-архитектура-компоненты.html)** — Control Plane, Node компоненты, сетевая модель
  - **[Развёртывание и сервисы](kubernetes/03-деплоймент-сервисы.html)** — Pods, Deployments, Services, Ingress, StatefulSets
  - **[Конфигурация и секреты](kubernetes/04-конфигурация-секреты.html)** — ConfigMaps, Secrets, Volumes, Storage
  - **[Мониторинг и логирование](kubernetes/05-мониторинг-логирование.html)** — Prometheus, Grafana, EFK/ELK, трассировка
  - **[Безопасность и политики](kubernetes/06-безопасность-и-политики.html)** — RBAC, NetworkPolicy, PSS, encryption и admission policies
  - **[Scheduling и autoscaling](kubernetes/07-scheduling-и-autoscaling.html)** — ресурсы, probes, размещение, PDB, HPA/VPA и node autoscaling
  - **[Доставка приложений](kubernetes/08-доставка-приложений.html)** — Helm, Kustomize, GitOps, rollout и rollback
  - **[Troubleshooting и disaster recovery](kubernetes/09-troubleshooting-и-disaster-recovery.html)** — production runbooks, backup и restore

→ [Перейти к материалам по Kubernetes](kubernetes/README.html)

### [AWS](aws/README.html) ☁️

Материалы по Amazon Web Services для backend- и platform-разработки:
  - **[Основы AWS для разработчика](aws/01-основы-aws.html)** — регионы и AZ, IAM, базовые сервисы, типовые архитектурные сценарии
  - **IAM и безопасность** — роли, политики, least privilege и практики безопасного доступа
  - **Compute / Storage / Databases** — выбор между EC2, ECS/EKS, Lambda, S3, RDS и DynamoDB

→ [Перейти к материалам по AWS](aws/README.html)

### [CI/CD](ci-cd/README.html) 🔄

Практики безопасной доставки изменений от Git до production:
  - **[Git workflow и code review](ci-cd/01-git-и-code-review.html)** — trunk-based development, GitFlow, небольшие PR, обязательные проверки, Conventional Commits и SemVer
  - **[Построение CI pipeline](ci-cd/02-построение-ci-pipeline.html)** — compile, анализ, тесты, packaging, image build, security checks и publication
  - **[Артефакты и promotion](ci-cd/03-артефакты-и-promotion.html)** — immutable artifacts, provenance, SBOM и audit trail
  - **[Релизы и deployment strategies](ci-cd/04-релизы-и-deployment-strategies.html)** — миграции БД, flags, rolling, blue-green, canary и rollback

→ [Перейти к материалам по CI/CD](ci-cd/README.html)

### [Паттерны проектирования](паттерны%20проектирования/README.html) 🏗️

Типовые решения часто встречающихся проблем при проектировании ПО:
  - **[Порождающие паттерны](паттерны%20проектирования/порождающие/README.html)** — Singleton, Factory Method, Abstract Factory, Builder, Prototype
  - **[Структурные паттерны](паттерны%20проектирования/структурные/README.html)** — Adapter, Bridge, Composite, Decorator, Facade, Flyweight, Proxy
  - **[Поведенческие паттерны](паттерны%20проектирования/поведенческие/README.html)** — Chain of Responsibility, Command, Iterator, Mediator, Memento, Observer, State, Strategy, Template Method, Visitor

→ [Перейти к материалам по паттернам проектирования](паттерны%20проектирования/README.html)


### [AI-агенты и инструменты](ai-агенты/README.html) 🤖

Практика использования AI-инструментов в ежедневной разработке:
  - **[Работа с агентами](ai-агенты/01-работа-с-агентами-скиллы-mcp-cli-и-сравнение.html)** — постановка задач, критерии приёмки, безопасный workflow
  - Конфигурация и поддержка скиллов для повторяемых задач
  - MCP-интеграции и CLI-подход для воспроизводимых изменений
  - Сравнение **Copilot / Claude / Codex** под разные сценарии

→ [Перейти к материалам по AI-агентам](ai-агенты/README.html)

### [System Design](system%20design/README.html) 🏛️

Принципы проектирования масштабируемых и надёжных распределённых систем:
  - Архитектурные компромиссы, CAP, SLA/SLO и оценка нагрузки
  - API, сетевое взаимодействие, ретраи, идемпотентность и rate limiting
  - Хранение данных, кэширование, асинхронность и event-driven интеграции
  - Масштабирование, отказоустойчивость, observability и безопасность
  - Отдельный практический материал по выбору стека метрик: Elastic Stack, open-source observability и Java-инструментирование
  - Разбор популярных задач и подготовка к system design interview

→ [Перейти к материалам по System Design](system%20design/README.html)

### [Практикумы](практикумы/README.html) 🧩

Открытые архитектурные кейсы без единственного «правильного» ответа:
  - **[Синхронный CRUD-сервис](практикумы/01-синхронный-crud-сервис.html)** — REST, PostgreSQL, миграции и масштабирование чтения
  - **[Event-driven обработка заказов](практикумы/02-event-driven-обработка-заказов.html)** — Kafka, saga, outbox и end-to-end идемпотентность
  - **[Высоконагруженные уведомления](практикумы/03-высоконагруженный-сервис-уведомлений.html)** — fan-out, backpressure, capacity planning и multi-region DR

→ [Перейти к практикумам](практикумы/README.html)

## 🗓️ Матрица актуальности разделов

Владелец всех разделов — сопровождающий репозитория. В колонке «Версии материалов» указан стек из паспортов глав или из примеров. «Полная ревизия» — дата зарегистрированной проверки всего раздела. Прочерк означает, что такая проверка пока не зарегистрирована. Точечные исправления перечислены в журнале и сохраняют прежний срок полной ревизии.

На **8 декабря 2026 года** срок полной ревизии наступил у **13 из 17 разделов**. В последней колонке указаны главы по их номерам в каталоге и конкретные вопросы, с которых стоит начать. Полная ревизия охватывает также остальные главы раздела.

| Раздел | Версии материалов | Интервал | Полная ревизия | Срок ревизии | Что сверить |
|---|---|---|---|---|---|
| [AI-агенты](ai-агенты/README.html) | Лаборатория: Codex CLI 0.159.2, MCP 2025-11-25 | 3 мес. | — | 2026-08-31 | В гл. 01 обновить сравнение продуктов от 4 августа. В октябре проверяли лабораторию и формат skill/MCP. |
| [AWS](aws/README.html) | Документация отдельных сервисов AWS | 3 мес. | — | 2026-08-31 | В гл. 01–10 сверить регионы, квоты и гарантии доставки по документации сервисов. Добавить к охвату практику DynamoDB (11). |
| [CI/CD](ci-cd/README.html) | Java 21, Kubernetes 1.34, SemVer 2.0.0 | 6 мес. | 2026-08-04 | 2027-02-04 | При очередной ревизии сверить версии инструментов в гл. 01–04 с workflow. |
| [Эволюция Java](java/05-java-versions.html) | Хронология до JDK 27 | 6 мес. | 2026-04-27 | 2026-10-27 | В гл. 05 перепроверить ранние релизы, советы по миграции и вопросы. Декабрьская сверка охватила JDK 26–27, PEM и сроки LTS. |
| [Spring](java/spring/README.html) | Framework 6.2.x, Boot 3.5.x, Data JPA 3.5.x | 6 мес. | — | 2026-08-31 | Начать с обзора Java 03 и глав Spring 01–02. В 03–07 проверить материал за пределами контрактов из PR №85. Для MVC использовать [сценарии MockMvc](https://github.com/dzmitry-ramaniuk/development-info-collector/pull/93). |
| [Kafka](очереди/кафка/README.html) | Эксплуатация: Kafka 4.0.0. Лаборатория Streams: 4.0.2 | 6 мес. | — | 2026-08-31 | Сверить архитектуру и эксплуатацию (01–02, 04, 10), для 03 и 05–09 проверить оставшиеся команды и конфигурации, включая Connect и ACL. |
| [Kubernetes](kubernetes/README.html) | Kubernetes 1.34 | 6 мес. | — | 2026-08-31 | Сверить поддерживаемые API и version skew. Начать с 01, 06–07 и 09, затем проверить манифесты и команды за пределами октябрьских исправлений в 02–05 и 08. |
| [Docker](docker/README.html) | Engine 28.x, Compose v2, OCI 1.1 | 6 мес. | 2026-08-04 | 2027-02-04 | Сверить команды Engine, BuildKit и Compose в гл. 01–04. |
| [PostgreSQL](базы%20данных/postgresql/README.html) | PostgreSQL 16–18, лаборатория на 18.6 | 12 мес. | — | 2026-08-31 | Начать с 01–04, 07–08 и 10. Для 05, 06 и 09 отделить проверенные SQL-сценарии от шагов восстановления и эксплуатации, включая физический PITR. |
| [Redis](базы%20данных/redis/README.html) | Redis Open Source 8.2.x | 6 мес. | 2026-08-04 | 2027-02-04 | Сверить команды, эксплуатационные примеры и Java-клиенты в гл. 01–04. |
| [Тестирование](тестирование/README.html) | Примеры: JUnit 5.12.2, Testcontainers 1.21.3, Boot 3.5.0 | 12 мес. | — | 2026-08-31 | Проверить диапазоны совместимости в 05–06 и инструменты в 08–10. Для 01–04 и 07 сверить оставшиеся фрагменты. Отправная точка для Boot 4 — [миграция одного Redis-теста](https://github.com/dzmitry-ramaniuk/development-info-collector/pull/94). |
| [Java Core, JVM, ORM и многопоточность](java/README.html) | Версии по главам: Java 17/21 для примеров, Hibernate ORM 6.6 для практикума | 18 мес. | — | 2026-08-31 | Проверить тюнинг JVM (Java 06), маппинги ORM (04), остальные примеры Core и многопоточности. Для глав 09–10 по потокам учесть декабрьскую сверку pinning. |
| [Базы данных, общие концепции](базы%20данных/README.html) | SQL и DDL для PostgreSQL 18 | 24 мес. | — | 2026-08-31 | В 01–03 сверить ограничения, результаты запросов и шаги миграций с первоисточниками. При добавлении глав доступ к первоисточникам был ограничен. [PR №71](https://github.com/dzmitry-ramaniuk/development-info-collector/pull/71) |
| [Очереди, общие концепции и ActiveMQ](очереди/README.html) | ActiveMQ Classic 6.1.5 в главе, 6.2.6 в тесте | 24 мес. | — | 2026-08-31 | Сверить гарантии доставки каждой системы. Версия embedded-брокера после PR №90, RabbitMQ и ссылки на SQS/SNS и Redis Streams разобраны в [PR №95](https://github.com/dzmitry-ramaniuk/development-info-collector/pull/95). |
| [Паттерны проектирования](паттерны%20проектирования/README.html) | Пять исполняемых примеров: Java 17, запуск на JDK 21 | 24 мес. | — | 2026-08-31 | В поведенческих начать с 01–03, 06 и 08. Проверить также порождающие и структурные паттерны, затем пояснения к пяти исполняемым примерам. |
| [System Design](system%20design/README.html) | Спецификации и инструменты по главам | 18 мес. | — | 2026-08-31 | Сверить вопросы и расчёты в 01–14. Для 02 проверить протоколы помимо HTTP, для 14 — запросы и метрики за пределами протестированных правил Prometheus. |
| [Практикумы](практикумы/README.html) | Java 21+, PostgreSQL 16–18, Kafka 3.7–4.x, Kubernetes 1.30+ | 12 мес. | 2026-08-04 | 2027-08-04 | Сверить рекомендации по стеку в 01–03 и воспроизвести сценарии приёмки. |

### Порядок ревизии

1. Откройте issue по [шаблону ревизии](https://github.com/dzmitry-ramaniuk/development-info-collector/issues/new?template=revision.md). Укажите тип проверки, целевые версии и список глав с примерами.
2. Сверьте утверждения с первоисточниками, проверьте код и команды на указанных версиях. В паспортах глав запишите даты, проверенные темы и результаты запуска.
3. Обновите обзорные страницы, ссылки и вопросы для самопроверки. В журнал внесите темы, главы и ссылку на issue или PR.
4. После проверки всего раздела обновите версии, дату полной ревизии и следующий срок по интервалу. При точечной проверке обновите версии затронутых материалов и перечень оставшихся задач.

### Краткий журнал актуальности

| Дата | Охват | Что проверили или изменили | PR |
|---|---|---|---|
| 2026-08-04 | Репозиторий | Ввели матрицу и шаблон ревизии. | [#68](https://github.com/dzmitry-ramaniuk/development-info-collector/pull/68) |
| 2026-08-04 | AWS 01–10 | Обновили ссылки на документацию сервисов, разобрали Lambda, S3 и гарантии доставки SQS/SNS/EventBridge. Практикум 11 добавлен позднее. | [#64](https://github.com/dzmitry-ramaniuk/development-info-collector/pull/64) |
| 2026-08-04 | Разделы с зарегистрированной августовской ревизией | Добавили четыре главы Redis, четыре главы Docker, четыре главы CI/CD и три архитектурных практикума. Версии и даты этих разделов приведены в матрице. | [#72](https://github.com/dzmitry-ramaniuk/development-info-collector/pull/72), [#73](https://github.com/dzmitry-ramaniuk/development-info-collector/pull/73), [#74](https://github.com/dzmitry-ramaniuk/development-info-collector/pull/74), [#77](https://github.com/dzmitry-ramaniuk/development-info-collector/pull/77) |
| 2026-10-15 | Поведенческие паттерны 04, 05, 07, 09, 10 | Собрали для Java 17 и выполнили на JDK 21 пять программ: Mediator, Memento, State, Template Method и Visitor. | [#82](https://github.com/dzmitry-ramaniuk/development-info-collector/pull/82) |
| 2026-10-15 | Java Core 01–11, [Hibernate](java/04-hibernate.html), многопоточность 03–04 и 06–10 | Уточнили контракты коллекций, merge/flush и query cache. Проверили примеры CAS, общего монитора, остановки пула, таймаута и отмены. | [#83](https://github.com/dzmitry-ramaniuk/development-info-collector/pull/83), [#84](https://github.com/dzmitry-ramaniuk/development-info-collector/pull/84) |
| 2026-10-15 | Spring 03–07, тестирование 01–04 и 06–07 | Проверили контракты Spring Data, прокси и JWT, уточнили сборку Testcontainers и совместимость схем Avro. | [#85](https://github.com/dzmitry-ramaniuk/development-info-collector/pull/85) |
| 2026-10-15 | PostgreSQL 05, 06, 09, Redis 01, Kafka 03 и 05–09, ActiveMQ 01 | Проверили ограничения партиций, стабильную маршрутизацию, TTL полей hash, Streams/Avro и повторную доставку JMS. Физический PITR и Connect → Elasticsearch остались для отдельного прогона. | [#86](https://github.com/dzmitry-ramaniuk/development-info-collector/pull/86) |
| 2026-10-15 | Инфраструктура и архитектура | Уточнили токены Cognito, conditional write в DynamoDB, доставку JAR и правила Prometheus. Обновили расчёты и критерии приёмки трёх практикумов, проверили MCP-лабораторию. | [#86](https://github.com/dzmitry-ramaniuk/development-info-collector/pull/86) |
| 2026-10-15 | Исполняемые примеры | В CI включили семь Maven-проектов и контейнерные сценарии Redis, PostgreSQL и Prometheus. | [#89](https://github.com/dzmitry-ramaniuk/development-info-collector/pull/89) |
| 2026-12-07 | [Пример ActiveMQ](очереди/activemq/examples/acknowledgement/pom.xml) | В POM обновили тестовый брокер Classic до 6.2.6. На момент слияния в инструкции к примеру ещё была указана версия 6.1.5. | [#90](https://github.com/dzmitry-ramaniuk/development-info-collector/pull/90) |
| 2026-12-07 | [Эволюция Java](java/05-java-versions.html), [вопросы о потоках](java/multithreading/09-interview-questions.html), [мониторы](java/multithreading/10-synchronized.html) | Сверили JDK 26–27 и статус PEM, уточнили поведение виртуального потока с монитором до и после JDK 24, проверили отказ запуска с двумя старыми флагами HotSpot на JDK 21. | [#91](https://github.com/dzmitry-ramaniuk/development-info-collector/pull/91) |

## 🧭 Рекомендуемые траектории изучения

### Если цель — стать уверенным Java Backend разработчиком
1. [Java Core](java/java-core/README.html) — понять устройство платформы, память, коллекции и современные возможности языка
2. [Многопоточность](java/multithreading/README.html) — разобраться с JMM, синхронизацией и шаблонами конкурентного программирования
3. [Базы данных](базы%20данных/README.html) — закрепить SQL, транзакции, индексы и производительность
4. [Spring Framework](java/spring/README.html) и [Hibernate/JPA](java/04-hibernate.html) — перейти к прикладной backend-разработке
5. [Тестирование](тестирование/README.html) — научиться проверять код и инфраструктурные сценарии
6. [Очереди](очереди/README.html) и [Kubernetes](kubernetes/README.html) — расширить стек до интеграции и эксплуатации
7. Закрепите путь в [практикумах](практикумы/README.html): CRUD → обработка заказов → высоконагруженные уведомления
6. [CI/CD](ci-cd/README.html) — связать review, проверки, артефакты и безопасный релиз
6. [Docker](docker/README.html) — упаковать Spring Boot, настроить зависимости и безопасный runtime
7. [Очереди](очереди/README.html) и [Kubernetes](kubernetes/README.html) — расширить стек до интеграции и эксплуатации

### Если цель — подготовка к собеседованию
- Начните с [Java Core](java/java-core/README.html) и [многопоточности](java/multithreading/README.html): это база для большинства технических интервью
- Затем повторите [PostgreSQL](базы%20данных/postgresql/README.html), [Spring](java/spring/README.html) и [тестирование](тестирование/README.html)
- В конце используйте [паттерны проектирования](паттерны%20проектирования/README.html) для систематизации архитектурного мышления и терминологии
- Затем перейдите к [System Design](system%20design/README.html), чтобы собрать отдельные технологии в целостные архитектурные решения
- Проведите mock-review решений из [практикумов](практикумы/README.html), защищая assumptions и альтернативные trade-offs

### Если цель — расширить кругозор по архитектуре и эксплуатации
- Изучите [очереди](очереди/README.html), чтобы понять event-driven подход и интеграцию сервисов
- Пройдите [CI/CD](ci-cd/README.html), чтобы связать изменение кода с проверяемым артефактом, rollout и rollback
- Начните с [Docker](docker/README.html), чтобы освоить сборку, сети, хранилища и ограничения контейнера
- Перейдите к [Kubernetes](kubernetes/README.html), чтобы связать разработку с эксплуатацией и production-развёртыванием
- Используйте [паттерны проектирования](паттерны%20проектирования/README.html) как мост между кодом, архитектурой и обсуждением решений на интервью
- Добавьте [System Design](system%20design/README.html), чтобы перейти от отдельных инструментов к проектированию end-to-end систем
- Примените материал последовательно в [CRUD, event-driven и high-load практикумах](практикумы/README.html)

### Если цель — перейти от теории к архитектурной практике

- Начните с [CRUD-сервиса](практикумы/01-синхронный-crud-сервис.html), связывая Java, Spring и PostgreSQL
- Затем выполните [обработку заказов](практикумы/02-event-driven-обработка-заказов.html), добавив Kafka и eventual consistency
- Завершите [сервисом уведомлений](практикумы/03-высоконагруженный-сервис-уведомлений.html), проверив capacity planning, эксплуатацию и DR
- На каждом этапе сравнивайте минимум два варианта и фиксируйте ADR, SLO, тесты и условия пересмотра решения

## 🎯 Как использовать

### Для подготовки к собеседованиям
1. Начните с обзорной страницы нужной технологии (README.md в каждом разделе)
2. Изучайте материалы последовательно, следуя нумерации файлов
3. Используйте разделы «Вопросы для самопроверки» в каждой теме
4. Практикуйтесь с примерами кода и упражнениями

### Для систематизации знаний
- Используйте материалы как справочник по конкретным темам
- Дополняйте своими заметками и ссылками
- Возвращайтесь к сложным темам периодически для закрепления

### Для изучения новых технологий
- Следуйте рекомендованному порядку изучения в каждом разделе
- Начинайте с основ, постепенно переходя к продвинутым темам
- Практикуйтесь: запускайте примеры, экспериментируйте с кодом
- Используйте примеры из материалов как отправную точку

## 💡 Принципы оформления материалов

- **Структурированность**: Каждая тема имеет оглавление, логичную структуру разделов и последовательное изложение
- **Практичность**: Материалы содержат примеры кода, практические советы и реальные use cases
- **Актуальность**: Информация обновляется с учётом современных версий технологий и best practices
- **Самодостаточность**: Каждый раздел содержит достаточно информации для понимания темы
- **Перекрёстные ссылки**: Связанные темы соединены ссылками для построения целостной картины знаний

### Паспорт актуальности

Каждый тематический файл содержит единый блок `## Актуальность материала` с датой проверки, целевой версией или диапазоном версий, статусом примеров и первичными источниками. Статусы примеров означают:

- **`current`** — примеры проверены для указанной целевой версии или диапазона и рекомендуются для новых решений;
- **`legacy`** — примеры оставлены для сопровождения существующих систем или исторического контекста и не рекомендуются как выбор по умолчанию;
- **`preview`** — примеры используют предварительные, экспериментальные или ещё не стабилизированные возможности.

Версионно-зависимые материалы рекомендуется перепроверять не реже одного раза в **6 месяцев**, а также после выхода новой major- или LTS-версии. Стабильные концептуальные страницы рекомендуется пересматривать раз в **12 месяцев**; их паспорт фиксирует дату проверки технических примеров, не ограничивая версией саму концепцию. Дату и номер версии следует указывать явно: формулировки без конкретного номера и даты не используются.

## 📝 Добавление материалов

Если вы хотите дополнить репозиторий:

1. Выберите подходящий каталог для новой темы
2. Создайте Markdown-файл с нумерацией (формат: `NN-название.md`)
3. Следуйте установленной структуре:
   - Заголовок первого уровня с названием темы
   - Оглавление для файлов с 2+ разделами
   - Введение с контекстом
   - Основные разделы с примерами
   - Вопросы для самопроверки
4. Обновите README в соответствующем разделе
5. Для сложных потоков/архитектуры добавляйте диаграммы Mermaid (через блоки ` ```mermaid ` с пустой строкой до и после блока)
6. Если на странице есть Mermaid, подключайте `<script type="module" src="../assets/mermaid-init.js"></script>` с корректным относительным путём (см. примеры в `system design/`)
7. Используйте относительные пути для внутренних ссылок

## 🤝 Вклад в развитие

Репозиторий развивается благодаря вашим предложениям и дополнениям:

- **Нашли неточность?** Откройте issue с описанием проблемы
- **Есть идея улучшения?** Предложите изменения через pull request
- **Хотите добавить новую тему?** Следуйте принципам оформления выше

Каждый вклад делает эти материалы лучше для всех! 🚀

---

**Добро пожаловать в образовательное пространство!** Используйте материалы для обучения, подготовки к собеседованиям и систематизации знаний. Делитесь репозиторием с коллегами и друзьями.
