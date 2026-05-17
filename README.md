# Distributed E-Commerce Backend System

A production-inspired distributed e-commerce backend built using Java 17, Spring Boot, PostgreSQL, Redis, Kafka, Docker, and microservices architecture.

## Architecture

The system follows a database-per-service microservices architecture.

```text
Client
  -> API Gateway
  -> Auth / Product / Inventory / Order Services
  -> PostgreSQL / Redis / Kafka
```

## Microservices

| Service | Responsibility |
|---|---|
| api-gateway | Single entry point and request routing |
| auth-service | User registration, login, JWT generation |
| product-service | Product management APIs |
| inventory-service | Stock management and Redis distributed locking |
| order-service | Idempotent order creation and Kafka event publishing |
| payment-service | Kafka consumer for payment simulation |

## Key Features

- Microservices architecture
- Database-per-service pattern
- JWT based stateless authentication
- Redis distributed locking to prevent overselling
- Idempotent order APIs using Idempotency-Key
- Kafka based asynchronous payment processing
- Docker Compose based infrastructure
- Layered Spring Boot structure: Controller, Service, Repository, DTO, Exception, Config

## Order Flow

```text
User places order
  -> API Gateway
  -> Order Service checks Idempotency-Key
  -> Order Service calls Inventory Service
  -> Inventory Service acquires Redis lock
  -> Stock is reserved
  -> Order is saved as PENDING
  -> OrderCreatedEvent is published to Kafka
  -> Payment Service consumes event
```

## Run Infrastructure

```bash
docker compose up -d
```

## Run Services

Open separate terminals:

```bash
cd auth-service && mvn spring-boot:run
cd product-service && mvn spring-boot:run
cd inventory-service && mvn spring-boot:run
cd order-service && mvn spring-boot:run
cd payment-service && mvn spring-boot:run
cd api-gateway && mvn spring-boot:run
```

## API Testing

### Register User

```http
POST http://localhost:8080/api/auth/register
```

```json
{
  "name": "Sanjeev",
  "email": "sanjeev@gmail.com",
  "password": "123456"
}
```

### Create Product

```http
POST http://localhost:8080/api/products
```

```json
{
  "name": "iPhone 15",
  "description": "Apple iPhone 15",
  "price": 70000
}
```

### Add Inventory

```http
POST http://localhost:8080/api/inventory
```

```json
{
  "productId": 1,
  "availableQuantity": 10
}
```

### Place Order

```http
POST http://localhost:8080/api/orders
Idempotency-Key: order-abc-123
```

```json
{
  "customerEmail": "sanjeev@gmail.com",
  "productId": 1,
  "quantity": 2,
  "totalAmount": 140000
}
```

## Interview Highlights

- Redis SETNX with TTL is used for product-level distributed locking.
- Idempotency-Key prevents duplicate orders during retries.
- Kafka decouples order creation and payment processing.
- Database-per-service improves loose coupling and independent scalability.
- Docker Compose simplifies local infrastructure setup.

## Future Improvements

- JWT validation at API Gateway
- Resilience4j circuit breaker
- Kafka retry and dead-letter topic
- Outbox pattern
- Optimistic locking in inventory table
- Centralized logging
- Prometheus and Grafana monitoring
- Testcontainers integration tests
