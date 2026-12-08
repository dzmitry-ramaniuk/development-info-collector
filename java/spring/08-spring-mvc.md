---
---

# Spring MVC: путь HTTP-запроса

## Содержание

1. [Актуальность материала](#актуальность-материала)
2. [Контракт расчёта стоимости](#контракт-расчёта-стоимости)
3. [Путь успешного запроса](#путь-успешного-запроса)
4. [Как MVC возвращает ошибку](#как-mvc-возвращает-ошибку)
5. [Два теста MockMvc](#два-теста-mockmvc)
6. [Вопросы для самопроверки](#вопросы-для-самопроверки)

## Актуальность материала

- **Дата проверки:** 8 декабря 2026 года.
- **Версии:** Spring Boot 3.5.0 управляет зависимостями Spring Framework 6.2.7 и Hibernate Validator 8.0.2.Final. Проект собирается для Java 17.
- **Статус примера:** `current` для указанного стека. Полный пример включает servlet-фильтр, контроллер, обработчик ошибок и два теста. [Исходный код](../../examples/spring-behavior/src/test/java/example/checks/MvcRequestContractTest.java) · [Версии зависимостей](../../examples/spring-behavior/pom.xml)
- **Первичные источники:** [обработка запроса](https://github.com/spring-projects/spring-framework/blob/v6.2.7/framework-docs/modules/ROOT/pages/web/webmvc/mvc-servlet/sequence.adoc), [валидация аргументов](https://github.com/spring-projects/spring-framework/blob/v6.2.7/framework-docs/modules/ROOT/pages/web/webmvc/mvc-controller/ann-validation.adoc), [ответы с ProblemDetail](https://github.com/spring-projects/spring-framework/blob/v6.2.7/framework-docs/modules/ROOT/pages/web/webmvc/mvc-ann-rest-exceptions.adoc), [регистрация фильтров в MockMvc](https://github.com/spring-projects/spring-framework/blob/v6.2.7/framework-docs/modules/ROOT/pages/testing/mockmvc/hamcrest/filters.adoc).

## Контракт расчёта стоимости

Интернет-магазин принимает `POST /quotes` с JSON и возвращает стоимость партии. Единица стоит 125 центов. Клиент может запросить от 1 до 100 единиц. Расчёт не создаёт заказ, поэтому успешный ответ имеет статус 200. Фильтр добавляет идентификатор запроса в заголовок `X-Request-Id` обоих ответов.

| Тело запроса | HTTP-статус | Content-Type ответа | Что получает клиент |
|---|---|---|---|
| `{"quantity":3}` | 200 | `application/json` | `{"totalCents":375}` |
| `{"quantity":0}` | 400 | `application/problem+json` | Код `invalid_quote` и массив `fields` со значением `quantity` |

## Путь успешного запроса

1. **Фильтр.** Servlet-контейнер передаёт запрос цепочке фильтров. В примере `RequestIdFilter` устанавливает заголовок ответа и вызывает `chain.doFilter(request, response)`. Цепочка передаёт управление следующему фильтру или сервлету. Фильтр также может завершить обработку здесь, например отправить ответ об отказе в доступе. [Цепочка Spring Security](07-spring-security.html)
2. **Маршрут.** Запрос достигает `DispatcherServlet`. Он запрашивает у `HandlerMapping` обработчик для HTTP-метода и пути с учётом условий маршрута. Здесь `@PostMapping` задаёт путь `/quotes`, метод POST и тип входного тела `application/json`.
3. **Аргументы.** `DispatcherServlet` выбирает `HandlerAdapter`. Для аннотированного метода адаптер подготавливает аргументы. Для `@RequestBody` конвертер сообщений читает JSON с помощью Jackson. Затем `@Valid` запускает Bean Validation для созданного объекта. При `quantity = 3` обе границы соблюдены.
4. **Контроллер и ответ.** Адаптер вызывает метод. Благодаря `@RestController` результат записывается в тело ответа. MVC выбирает представление с учётом заголовка `Accept` и доступных конвертеров. Для JSON Jackson сериализует `Quote`. Управление возвращается через цепочку фильтров.

```java
record QuoteRequest(@Min(1) @Max(100) int quantity) {}
record Quote(int totalCents) {}

@RestController
class QuoteController {
    @PostMapping(path = "/quotes", consumes = MediaType.APPLICATION_JSON_VALUE)
    Quote calculate(@Valid @RequestBody QuoteRequest request) {
        return new Quote(125 * request.quantity());
    }
}
```

Servlet-фильтр работает на границе запроса и ответа. У MVC-интерцептора другая точка входа: его `preHandle` получает уже выбранный обработчик перед вызовом адаптера. Для метки запроса достаточно фильтра. Если для метрики нужна аннотация конкретного метода контроллера, её удобно прочитать из `HandlerMethod` в интерцепторе.

## Как MVC возвращает ошибку

Ноль — допустимое число в JSON. Jackson создаёт `QuoteRequest`, затем валидатор обнаруживает нарушение `@Min(1)`. У параметра с `@Valid @RequestBody` в этом методе нет следующего аргумента `BindingResult`, поэтому подготовка аргумента завершается исключением `MethodArgumentNotValidException`. Метод `calculate` до умножения не доходит.

`DispatcherServlet` передаёт исключение цепочке `HandlerExceptionResolver`. Один из её участников ищет подходящий `@ExceptionHandler`, в нашем случае в `@RestControllerAdvice`. Обработчик создаёт `ProblemDetail` со статусом 400, стабильным кодом `invalid_quote` и именами полей из `BindingResult`. Клиент может подсветить поле по имени, даже если описание ошибки переведено на другой язык.

```json
{
  "type": "about:blank",
  "title": "Bad Request",
  "status": 400,
  "detail": "Проверьте значения полей запроса.",
  "instance": "/quotes",
  "code": "invalid_quote",
  "fields": ["quantity"]
}
```

Если передать синтаксически некорректный JSON, чтение тела прервётся раньше в `HttpMessageConverter`. В этом случае возникает `HttpMessageNotReadableException`. Для ограничений непосредственно в сигнатуре метода, например `@Min` на `@RequestParam`, Spring MVC 6.2 применяет валидацию метода и может вернуть `HandlerMethodValidationException`. Обработчик из примера отвечает за один случай — ошибку валидации объекта запроса.

## Два теста MockMvc

`MockMvc` выполняет запрос через MVC с servlet-объектами запроса и ответа в памяти. В примере `standaloneSetup` получает контроллер, `setControllerAdvice` регистрирует обработчик ошибок, а `addFilters` подключает фильтр идентификатора. Такой тест проверяет маршрутизацию, чтение и запись JSON, валидацию и формат ошибки. Порядок фильтров и автоконфигурацию реального приложения проверяют тестом с его Spring-контекстом. [Выбор теста в Spring Boot](../../тестирование/04-spring-boot-test.html)

Запуск из корня репозитория:

```bash
mvn -f examples/spring-behavior/pom.xml -Dtest=MvcRequestContractTest test
```

- `calculatesQuoteFromJson` отправляет три единицы, проверяет статус 200, тип JSON, заголовок `X-Request-Id` и итог в 375 центов.
- `rejectsQuantityOutsideRange` отправляет ноль, проверяет заголовок, статус 400, тип `application/problem+json`, код ошибки и поле `quantity`. Проверка тела отличает ожидаемую ошибку валидации от другого ответа с тем же статусом.

Упражнение: расширьте тест на граничные значения 100 и 101. Для первого ожидается сумма 12 500 центов, для второго — ошибка поля `quantity`.

## Вопросы для самопроверки

1. **Кто выбирает метод контроллера, а кто его вызывает?** `HandlerMapping` находит обработчик, а выбранный диспетчером `HandlerAdapter` готовит аргументы и вызывает его.
2. **Почему у ответа 400 есть `X-Request-Id`, хотя метод контроллера не выполнился?** Фильтр выставил заголовок до передачи управления в MVC.
3. **Что проверить, если MockMvc возвращает 400 с неожиданным телом?** Посмотрите тип исключения через `MvcResult.getResolvedException()`, регистрацию advice и тип содержимого. Это помогает отличить ошибку чтения JSON от ограничения DTO.
