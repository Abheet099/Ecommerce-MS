# Local Development

## Goal

Develop and run the full system locally with repeatable setup.

## Required Tools

- Java 21
- Maven or Gradle, depending on generated services
- Docker
- Docker Compose
- PostgreSQL client, optional
- Kafka or RabbitMQ tooling, optional

## Local Infrastructure

Use Docker Compose for:

- PostgreSQL
- Kafka or RabbitMQ
- Redis, if cart/session caching is added
- Jaeger or Zipkin
- Prometheus and Grafana, later

## Service Startup Order

Initial expected order:

```text
1. Infrastructure: database and broker
2. Identity Service
3. Catalog Service
4. Inventory Service
5. Cart Service
6. Order Service
7. Payment Service
8. Shipping Service
9. Notification Service
10. Reporting Service
11. API Gateway
```

## Configuration

Use environment variables for:

- database URL
- database user
- database password
- broker URL
- JWT signing configuration
- service URLs

## Local URLs

Suggested ports:

```text
api-gateway:          8080
identity-service:    8081
catalog-service:     8082
cart-service:        8083
order-service:       8084
inventory-service:   8085
payment-service:     8086
shipping-service:    8087
notification-service:8088
reporting-service:   8089
```

## Documentation

Each service should expose Swagger/OpenAPI documentation when running locally.

