# Missed-Event Detector

Alerts when an expected event never arrives, for example an order paid but not shipped in time.

**Stack:** Java 17, Spring Boot, Kafka, PostgreSQL, React, Docker

**[Watch the demo] https://youtu.be/J7HdBbf5jTU**

![Dashboard](docs/dashboard.png)

## How it works
```mermaid
flowchart LR
  A[API] --> B[Kafka] --> C[Consumer] --> D[(PostgreSQL)]
  E[Deadline checker] --> D
  F[Dashboard] --> A
  F --> G[Expectations API] --> D
```

## Features
- Configurable rules with deadlines
- Events keyed by order ID in Kafka
- Scheduled detection of missed deadlines
- Retries and a dead-letter topic
- Live dashboard

## Run locally
```
docker compose up -d
gradlew bootRun
cd dashboard
npm install
npm run dev
```

Create a rule first:
```
curl -X POST http://localhost:8080/api/rules -H "Content-Type: application/json" -d "{\"name\":\"Ship paid orders\",\"startEvent\":\"ORDER_PAID\",\"expectedEvent\":\"ORDER_SHIPPED\",\"timeoutSeconds\":60}"
```

## Load test (local, event publishing API)
About 560 requests/sec, p99 182 ms, 14 errors in about 6,000 requests (10 connections, 10 seconds).