# Architecture

## Architecture Style

The target architecture is an event-driven microservices system for an e-commerce backend. Each service owns a business capability and its own data store.

```text
Client Apps
    |
    v
API Gateway
    |
    +--> Identity Service
    +--> Catalog Service
    +--> Cart Service
    +--> Order Service
    +--> Inventory Service
    +--> Payment Service
    +--> Shipping Service
    +--> Notification Service
    +--> Reporting Service

Message Broker:
Kafka or RabbitMQ
```

## Key Decisions

- Use Java 21 and Spring Boot.
- Use Spring Cloud Gateway for the API Gateway.
- Use PostgreSQL for service-owned databases.
- Use Kafka or RabbitMQ for asynchronous domain events.
- Use JWT for authentication.
- Use role-based authorization.
- Use OpenAPI/Swagger for API documentation.
- Use Docker Compose for local development.

## Communication

Use synchronous REST when an immediate response is required.

Examples:

- Product browsing
- Cart updates
- Login
- Admin product updates

Use asynchronous events for business outcomes and background work.

Examples:

- Order created
- Inventory reserved
- Payment completed
- Shipment created
- Notification requested

## Cross-Cutting Concerns

- Correlation ID on every request and event
- Structured logging
- Timeouts for service calls
- Retries only for safe operations
- Circuit breakers for unstable dependencies
- Idempotency for checkout and payment
- Dead-letter queues for failed event processing

