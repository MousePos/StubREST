# Microcredit Stub

HTTP-заглушка системы процессинга микрокредитов. Приложение имитирует работу внешней системы, обрабатывающей запросы на проверку задолженностей, подтверждение платежей и удаление транзакций.

## 1. Технологический стек

- Java 21
- Spring Boot 4.1.3
- Maven
- Spring Web MVC
- Spring Boot Actuator
- Micrometer
- H2 Database
- Spring Data JPA
- Swagger / OpenAPI

## 2. Требования

Для запуска приложения необходимы:

- JDK 21 или выше;
- Maven (можно использовать встроенный Maven Wrapper).

## 3. Сборка проекта

Клонировать репозиторий:

```bash
git clone https://github.com/MousePos/StubREST.git
cd StubREST
```

Собрать проект:

```bash
./mvnw clean package
```

Для Windows:

```powershell
.\mvnw.cmd clean package
```

После успешной сборки исполняемый JAR-файл будет находиться в директории:

```text
target/microcredit-stub-0.0.1-SNAPSHOT.jar
```

## 4. Запуск приложения

Приложение поддерживает три профиля:

| Профиль | Порт | Задержка удаления транзакции |
|---|---:|---:|
| По умолчанию | 8080 | 1 секунда |
| test1 | 7770 | 2 секунды |
| test2 | 7775 | 4 секунды |

Для всех профилей установлены параметры JVM:

- Начальный размер кучи: 2 ГБ (`-Xms2g`);
- Максимальный размер кучи: 4 ГБ (`-Xmx4g`).

### 4.1. Запуск профиля по умолчанию

Через Maven:

```powershell
.\mvnw.cmd spring-boot:run
```

Через JAR:

```powershell
java -Xms2g -Xmx4g -jar target/microcredit-stub-0.0.1-SNAPSHOT.jar
```

Приложение будет доступно по адресу:

```text
http://localhost:8080
```

### 4.2. Запуск профиля test1

Через Maven:

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=test1"
```

Через JAR:

```powershell
java -Xms2g -Xmx4g -jar target/microcredit-stub-0.0.1-SNAPSHOT.jar --spring.profiles.active=test1
```

Приложение будет доступно по адресу:

```text
http://localhost:7770
```

### 4.3. Запуск профиля test2

Через Maven:

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=test2"
```

Через JAR:

```powershell
java -Xms2g -Xmx4g -jar target/microcredit-stub-0.0.1-SNAPSHOT.jar --spring.profiles.active=test2
```

Приложение будет доступно по адресу:

```text
http://localhost:7775
```

## 5. REST API

Все запросы и ответы используют JSON, кроме метода удаления транзакции, который возвращает текстовый ответ.

### 5.1. Проверка задолженностей клиента

**Метод:** GET

**URL:**

```text
/v2/checkAccount?acc={account}&days={days}
```

**Параметры запроса:**

| Параметр | Тип | Описание |
|---|---|---|
| acc | String | Номер счёта клиента |
| days | Integer | Количество задолженностей в ответе |

**Пример запроса:**

```http
GET /v2/checkAccount?acc=1234567890&days=2
```

**Пример ответа:**

HTTP 202 Accepted

```json
{
  "account": "1234567890",
  "vip-client": false,
  "blocked": false,
  "inn": "1234567890111",
  "debt": [
    {
      "sum": 1000,
      "description": "parking"
    },
    {
      "sum": 3000,
      "description": "gkh"
    }
  ]
}
```

**Логика работы:**

- `account` — номер счёта, переданный в параметре `acc`;
- `vip-client` — `true`, если последняя цифра номера счёта нечётная;
- `blocked` — всегда `false`;
- `inn` — номер счёта с добавлением строки `111`;
- `debt` — массив задолженностей размером `days`;
- задолженности формируются поочерёдно: `parking` — 1000, `gkh` — 3000.

### 5.2. Подтверждение платежа

**Метод:** POST

**URL:**

```text
/v2/payment/
```

**Заголовок запроса:**

```http
BankCode: 22
Content-Type: application/json
```

**Тело запроса:**

```json
{
  "transaction_id": "T-342-67777",
  "sum": 133.12,
  "need_processing": true
}
```

**Пример ответа:**

HTTP 200 OK

```json
{
  "transaction_id": "T-342-67777",
  "bank_bik": "2345678997",
  "status": "accepted",
  "contact": [
    {
      "name": "HL pay company",
      "telecom": [
        "43t5h7",
        "k8fg534",
        "67hr333f",
        "gj6iire"
      ]
    }
  ]
}
```

**Дополнительный заголовок ответа:**

```http
ProcessingTIme: dd-MM-yyyy HH:mm:ss
```

**Логика работы:**

- `transaction_id` копируется из запроса;
- `bank_bik` — фиксированное значение;
- `status` — всегда `accepted`;
- `contact.name` — `HL pay company`;
- количество элементов `telecom` определяется суммой цифр значения `BankCode`.

Например, для `BankCode: 22` сумма цифр равна 4, поэтому массив `telecom` содержит четыре элемента.

### 5.3. Удаление транзакции

**Метод:** DELETE

**URL:**

```text
/v1/transactions/cleare/{id}
```

**Пример запроса:**

```http
DELETE /v1/transactions/cleare/12345
```

**Ответ:**

HTTP 100

```text
deleted success
```

**Логика работы:**

Перед ответом приложение выполняет задержку, зависящую от активного профиля:

- По умолчанию — 1 секунда;
- test1 — 2 секунды;
- test2 — 4 секунды.

## 6. Документация API (Swagger)

Для просмотра интерактивной документации используется Swagger UI.

Адрес для профиля по умолчанию:

```text
http://localhost:8080/swagger-ui/index.html
```

Swagger позволяет просматривать описание методов, параметры запросов, примеры тел запросов и ответов.

Спецификация OpenAPI доступна по адресу:

```text
http://localhost:8080/v3/api-docs
```

## 7. База данных H2

В проекте используется H2 Database.

Параметры подключения:

| Параметр | Значение |
|---|---|
| JDBC URL | `jdbc:h2:mem:microcreditdb` |
| Driver Class | `org.h2.Driver` |
| User Name | `sa` |
| Password | пустой |

Веб-интерфейс базы данных:

```text
http://localhost:8080/h2-console
```

База данных работает в оперативной памяти. Данные не сохраняются после остановки приложения.

## 8. Логирование

Логирование выполняется средствами SLF4J / Logback.

Файл журнала:

```text
logs/microcredit-stub.log
```

В журнал записываются вызовы методов заглушки и информация о выполнении операций.

Уровень логирования настраивается в `application.yml`.

## 9. Мониторинг и метрики (Spring Boot Actuator + Micrometer)

Для мониторинга приложения используется Spring Boot Actuator с Micrometer.

Основные адреса:

| URL | Назначение |
|---|---|
| `/actuator/health` | Проверка состояния приложения |
| `/actuator/metrics` | Список доступных метрик |
| `/actuator/metrics/jvm.memory.used` | Использование памяти JVM |
| `/actuator/metrics/http.server.requests` | Метрики HTTP-запросов |

Примеры собираемых метрик:

- `jvm.memory.used` — используемая память JVM;
- `jvm.threads.live` — количество активных потоков;
- `process.cpu.usage` — загрузка процессора процессом;
- `http.server.requests` — количество и время обработки HTTP-запросов;
- `jdbc.connections.active` — активные подключения к базе данных;
- `jvm.gc.pause` — время пауз сборщика мусора.

## 10. Конфигурационные файлы

Настройки приложения находятся в директории:

```text
src/main/resources/
```

Используются следующие файлы:

| Файл | Назначение |
|---|---|
| `application.yml` | Основная конфигурация |
| `application-test1.yml` | Конфигурация профиля test1 |
| `application-test2.yml` | Конфигурация профиля test2 |

Профили позволяют изменять порт приложения и задержку обработки запросов без изменения исходного кода.

## 11. Структура проекта

```text
StubREST/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── ru/example/microcredit_stub/
│   │   │       ├── config/
│   │   │       ├── controller/
│   │   │       ├── dto/
│   │   │       ├── service/
│   │   │       └── MicrocreditStubApplication.java
│   │   └── resources/
│   │       ├── application.yml
│   │       ├── application-test1.yml
│   │       └── application-test2.yml
│   └── test/
├── logs/
├── target/
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

## 12. Остановка приложения

Для остановки приложения, запущенного из терминала, нажмите:

```text
Ctrl + C
```

---

**Проект:** Microcredit Stub  
**Назначение:** имитация HTTP API системы процессинга микрокредитов.
