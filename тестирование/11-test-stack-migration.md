---
---

# Миграция интеграционного теста Redis на Spring Boot 4

## Содержание

1. [Актуальность материала](#актуальность-материала)
2. [Контракт теста](#контракт-теста)
3. [Версии, зависимости и импорты](#версии-зависимости-и-импорты)
4. [Запуск и проверка результата](#запуск-и-проверка-результата)
5. [Упражнение и самопроверка](#упражнение-и-самопроверка)

## Актуальность материала

- **Дата проверки:** 8 декабря 2026 года.
- **Целевые версии:** Spring Boot 3.5.8 и 4.0.6. Точные версии JUnit и Testcontainers приведены ниже.
- **Статус примера:** `current` для двух указанных сборок. Один тест скомпилирован под Java 17 и выполнен на OpenJDK 21.0.13 с Docker и образом `redis:7.2.8-alpine`.
- **Первичные источники:** [BOM Spring Boot 3.5.8](https://repo.maven.apache.org/maven2/org/springframework/boot/spring-boot-dependencies/3.5.8/spring-boot-dependencies-3.5.8.pom), [BOM Spring Boot 4.0.6](https://repo.maven.apache.org/maven2/org/springframework/boot/spring-boot-dependencies/4.0.6/spring-boot-dependencies-4.0.6.pom), [руководство по миграции Spring Boot 4](https://github.com/spring-projects/spring-boot/wiki/Spring-Boot-4.0-Migration-Guide), [Testcontainers в Spring Boot 4](https://docs.spring.io/spring-boot/4.0/reference/testing/testcontainers.html), [JUnit 6.0.3](https://docs.junit.org/6.0.3/overview.html).

## Контракт теста

Сервис записывает заказ с ключом `order:42`. Первая условная запись должна создать ключ, а повторная попытка — сохранить исходное значение. В Redis этому соответствует команда `SET key value NX`. Обе сборки компилируют один [RedisIT.java](../examples/testing/src/test/java/learning/testing/RedisIT.java) и проверяют три наблюдаемых результата через клиент приложения:

```java
var orders = template.opsForValue();
assertEquals(Boolean.TRUE, orders.setIfAbsent("order:42", "created"));
assertEquals(Boolean.FALSE, orders.setIfAbsent("order:42", "changed"));
assertEquals("created", orders.get("order:42"));
```

JUnit Jupiter запускает тест. Расширение Testcontainers поднимает отдельный Redis, Docker назначает свободный порт хоста. Через `@DynamicPropertySource` Spring получает адрес из `getHost()` и порт из `getFirstMappedPort()`. Контекст `@SpringBootTest` создаёт `StringRedisTemplate` с этими настройками. Так тест обнаружит и нарушение семантики команды, и ошибку конфигурации клиента. После метода `@DirtiesContext` закрывает контекст вместе с пулом подключений. При завершении класса расширение останавливает Redis.

## Версии, зависимости и импорты

| Компонент | Исходная сборка | После миграции |
|---|---|---|
| Spring Boot | 3.5.8 | 4.0.6 |
| JUnit Jupiter | 5.12.2 | 6.0.3 |
| Testcontainers | 1.21.3 | 2.0.5 |
| Расширение Testcontainers для Jupiter | `org.testcontainers:junit-jupiter` | `org.testcontainers:testcontainers-junit-jupiter` |
| Maven Failsafe | 3.5.3 | 3.5.5 из Spring Boot parent |
| Redis | `redis:7.2.8-alpine` | Тот же образ |

В [исходном POM](../examples/testing/pom.xml) версии JUnit и Testcontainers закреплены своими BOM. Версии Spring задаёт `spring-boot-dependencies:3.5.8`. В [новом POM](../examples/testing/boot4/pom.xml) `spring-boot-starter-parent:4.0.6` управляет зависимостями и Maven-плагинами. При переносе удалите старые закрепления JUnit 5 и Testcontainers 1, обновите координаты расширения и проверьте итоговое дерево. Важная деталь: имя артефакта Jupiter самого JUnit сохраняется.

```xml
<!-- JUnit Jupiter до и после миграции -->
<dependency>
  <groupId>org.junit.jupiter</groupId>
  <artifactId>junit-jupiter</artifactId>
  <scope>test</scope>
</dependency>
<!-- Расширение Testcontainers в линии 2.x -->
<dependency>
  <groupId>org.testcontainers</groupId>
  <artifactId>testcontainers-junit-jupiter</artifactId>
  <scope>test</scope>
</dependency>
```

Для используемых здесь классов импорты совпадают на обеих версиях:

```java
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
```

Эта пара POM проверяет `GenericContainer` и полный Spring-контекст. Для другого проекта отдельно сверьте координаты используемого контейнерного модуля и пакет каждой аннотации тестового среза Spring Boot. При диагностике разрешённых версий запустите `mvn dependency:tree` с нужным POM и фильтром `-Dincludes=org.junit.jupiter:*,org.testcontainers:*`, заключив фильтр в кавычки.

## Запуск и проверка результата

Из корня репозитория выполните обе команды. Нужны полный JDK 17+, Maven 3.9 и работающий Docker с доступом к образам Redis и служебным образам Testcontainers.

```bash
mvn -f examples/testing/pom.xml -Pcontainers clean verify
mvn -f examples/testing/boot4/pom.xml clean verify
```

В исходной сборке фаза `test` выполняет 11 тестов Mockito и Avro, а профиль `containers` добавляет запуск `RedisIT` через Failsafe. Новый POM компилирует только общий исходник `RedisIT` и привязывает Failsafe к `integration-test` и `verify` по умолчанию. Обычная команда `mvn test` завершится до интеграционного теста.

Проверьте `target/failsafe-reports/learning.testing.RedisIT.txt` в каталоге **каждого** POM. Ожидается `Tests run: 1, Failures: 0, Errors: 0, Skipped: 0`. Ошибка обнаружения Docker прерывает тест, а недоступный Redis приводит к ошибке подключения клиента. Разбор жизненного цикла контейнеров есть в [главе о Testcontainers](02-testcontainers.html).

## Упражнение и самопроверка

1. Замените условную запись при повторной попытке на обычный `set`, удалив проверку её возвращаемого значения. Запустите обе сборки. Объясните, почему последняя проверка теперь получает `changed`. Верните исходный тест.
2. **Почему CI проверяет один исходный файл дважды?** Одинаковые команды, данные и утверждения позволяют увидеть изменение поведения при смене зависимостей. Раздельные каталоги сборки хранят отдельные отчёты.
3. **Почему проверки первой записи недостаточно?** Обычный `SET` тоже пройдёт этот сценарий. Повторная запись и чтение обнаруживают перезапись ключа.
4. **Что проверить, если Maven скачал JUnit 6, но расширение контейнеров не загрузилось?** Сверьте координаты расширения, фактически разрешённые версии в дереве зависимостей и запуск теста через Failsafe.
