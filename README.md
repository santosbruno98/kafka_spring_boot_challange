# Calculator REST API

A RESTful calculator API built with Spring Boot and Apache Kafka, structured as a multi-module Gradle project.

---

## Prerequisites

- [Docker Desktop](https://www.docker.com/products/docker-desktop/) — the only requirement to run the project

No Java or Gradle installation needed. Everything runs inside containers.

---

## How to Build and Run

```bash
docker compose up --build
```

This builds and starts all services:

| Service | Description | Port |
|---|---|---|
| `rest` | HTTP API — accepts calculator requests | `8080` |
| `calculator` | Worker — processes requests from Kafka | internal |
| `kafka` | Message broker | internal |
| `zookeeper` | Kafka dependency | internal |
| `kafka-ui` | Kafka admin interface | `8081` |

To stop everything:

```bash
docker compose down
```

---

## Running Tests

```bash
docker run --rm  -v "$(pwd):/app" -w /app gradle:8.7-jdk21 ./gradlew test --no-daemon
```

---

## API Endpoints

All endpoints accept GET requests with two numeric parameters `a` and `b`.
Supports arbitrary precision signed decimal numbers.

### Sum
```
GET http://localhost:8080/sum?a=1&b=2
```
```json
{
  "calculationId": "a1b2c3d4-e5f6-...",
  "result": 3,
  "error": null
}
```

### Subtract
```
GET http://localhost:8080/subtract?a=5&b=3
```
```json
{
  "calculationId": "a1b2c3d4-e5f6-...",
  "result": 2,
  "error": null
}
```

### Multiply
```
GET http://localhost:8080/multiply?a=4&b=3
```
```json
{
  "calculationId": "a1b2c3d4-e5f6-...",
  "result": 12,
  "error": null
}
```

### Divide
```
GET http://localhost:8080/divide?a=10&b=3
```
```json
{
  "calculationId": "a1b2c3d4-e5f6-...",
  "result": 3.3333333333,
  "error": null
}
```

---

## Error Responses

**Division by zero — 500:**
```
GET http://localhost:8080/divide?a=5&b=0
```
```json
{
  "calculationId": "a1b2c3d4-e5f6-...",
  "result": null,
  "error": "Division by zero is not allowed"
}
```

**Invalid input — 400:**
```
GET http://localhost:8080/sum?a=abc&b=3
```
```json
{
  "calculationId": null,
  "result": null,
  "error": "Invalid value 'abc' for parameter 'a': expected a numeric value"
}
```

---

## X-Correlation-ID

Each request is assigned a unique identifier. You can supply your own via request header or the API generates one automatically.

**Optional request header:**
```
X-Correlation-ID: my-custom-id
```

**Always returned in the response header and body:**
```
X-Correlation-ID: my-custom-id
```

> **Note:** Requests rejected before reaching the controller (e.g. invalid parameter type) do not carry a correlation ID, as no request context is established before Spring's parameter binding fails.

This ID is propagated through Kafka and included in all log lines across both modules.

---

## Kafka UI

```
http://localhost:8081
```

Kafka UI gives you a visual view of what is happening inside the message broker.

**What to look at:**

- **Topics** — `calculation-request` and `calculation-response`
- **Messages** — click a topic → Messages tab to see the JSON payloads flowing between the REST and calculator modules in real time
- **Consumer Groups** — `rest-group` and `calculator-group`, showing their current offsets and lag

---

## Architecture

```
HTTP Client
    ↓
REST module (port 8080)
    ↓  Kafka: calculation-request topic
Calculator module
    ↓  Kafka: calculation-response topic
REST module
    ↓
HTTP Response
```

### Modules

| Module | Role |
|---|---|
| `rest` | Receives HTTP requests, sends to Kafka, waits for response, returns result |
| `calculator` | Consumes requests from Kafka, performs arithmetic, sends result back |
| `kafka` | Shared library — DTOs, Kafka topic config, producer and consumer beans |
