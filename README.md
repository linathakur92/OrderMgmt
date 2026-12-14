# Order Management System

A microservices-based Order Management application built using Java, Spring Boot, Apache Kafka and PostgreSQL.

## Technology Stack

- Java 21
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Apache Kafka
- Docker
- Gradle
- REST API

## Project Structure

```text
OrderMgmt/
├── order-service/
│   └── Order creation and Kafka Producer
│
├── order-processor/
│   └── Kafka Consumer and Order Processing
│
└── README.md
```

## Architecture

```text
Client
  |
  v
Order Service
  |
  v
PostgreSQL
  |
  v
Kafka Producer
  |
  v
Kafka Topic
  |
  v
Kafka Consumer
  |
  v
Order Processor
```

## Main Features

### Order Service
- Create orders through REST APIs.
- Store order details in PostgreSQL.
- Publish order events to Kafka.

### Order Processor
- Consume messages from Kafka.
- Process incoming order events.
- Update order status.

## How to Run

1. Start Docker and Kafka.
2. Start PostgreSQL.
3. Run Order Service.
4. Run Order Processor.
5. Test REST APIs using Postman.

## Future Enhancements

- Centralized exception handling.
- Kafka retry mechanism and Dead Letter Topic.
- Unit and integration testing.
- Docker Compose.
- CI/CD using GitHub Actions.

## Author

Java Backend Developer