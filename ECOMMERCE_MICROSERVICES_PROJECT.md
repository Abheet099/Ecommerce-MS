# Microservices 101: Enterprise E-Commerce Platform

## 1. Project Overview

This project is an enterprise-style e-commerce backend designed to learn microservices architecture, distributed system design, and professional engineering practices used in real IT environments.

The application allows customers to browse products, manage carts, place orders, make payments, reserve inventory, track shipping, and receive notifications. Admin users can manage products, stock, orders, and reports.

The goal is not only to build features, but to practice how real microservice systems are planned, designed, deployed, monitored, and maintained.

## 2. Business Scope

### Core Capabilities

- Customer registration and login
- Product browsing and product detail viewing
- Cart management
- Order placement
- Inventory reservation
- Mock payment processing
- Shipment creation and tracking
- Customer notifications
- Admin product and inventory management
- Admin sales and order reporting

### User Roles

- `CUSTOMER`: Browses products, manages cart, places orders, tracks shipments
- `ADMIN`: Manages products, inventory, orders, and reports
- `SUPPORT`: Views customer orders and shipment status for support workflows

## 3. High-Level Architecture

The system follows a microservices architecture where each service owns a specific business capability and has its own database.

Clients communicate with the platform through an API Gateway. Services communicate using REST for synchronous request-response operations and messaging for asynchronous business events.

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
Kafka or RabbitMQ for domain events
```

## 4. Service Boundaries

### 4.1 API Gateway

The API Gateway is the single entry point for external clients.

Responsibilities:

- Route requests to internal services
- Validate authentication tokens
- Apply rate limiting
- Add or propagate correlation IDs
- Centralize cross-cutting request concerns

The gateway should not contain business logic.

### 4.2 Identity Service

The Identity Service manages users, authentication, and authorization.

Responsibilities:

- Register users
- Login users
- Issue JWT tokens
- Manage roles and permissions
- Provide user identity information to other services when needed

Owned data:

- Users
- Roles
- Credentials
- Refresh tokens, if used

### 4.3 Catalog Service

The Catalog Service manages product information.

Responsibilities:

- Create, update, and deactivate products
- Manage product categories
- Expose product listing and product detail APIs
- Support search and filtering

Owned data:

- Products
- Categories
- Product images or image references
- Product attributes

### 4.4 Inventory Service

The Inventory Service owns stock availability and reservations.

Responsibilities:

- Track available stock
- Reserve stock during checkout
- Release reserved stock when checkout fails
- Confirm stock deduction after successful payment
- Publish inventory-related events

Owned data:

- Stock records
- Stock reservations
- Inventory transaction history

### 4.5 Cart Service

The Cart Service manages customer shopping carts.

Responsibilities:

- Add items to cart
- Update item quantities
- Remove items from cart
- Clear cart after successful order
- Validate cart contents before checkout

Owned data:

- Customer carts
- Cart items

### 4.6 Order Service

The Order Service owns the order lifecycle and coordinates the checkout process.

Responsibilities:

- Create orders
- Track order status
- Start the checkout saga
- React to inventory, payment, and shipping outcomes
- Publish order-related events

Possible order statuses:

- `PENDING`
- `INVENTORY_RESERVED`
- `PAYMENT_PENDING`
- `PAYMENT_COMPLETED`
- `CONFIRMED`
- `SHIPPED`
- `DELIVERED`
- `CANCELLED`
- `FAILED`

Owned data:

- Orders
- Order items
- Order status history

### 4.7 Payment Service

The Payment Service simulates payment processing.

Responsibilities:

- Process payment requests
- Simulate payment success and failure
- Support refunds
- Publish payment events
- Handle idempotent payment requests

Owned data:

- Payments
- Payment attempts
- Refunds

### 4.8 Shipping Service

The Shipping Service manages shipment creation and tracking.

Responsibilities:

- Create shipments for confirmed orders
- Update shipment status
- Simulate external carrier integration
- Publish shipping events

Owned data:

- Shipments
- Shipment tracking history
- Carrier references

### 4.9 Notification Service

The Notification Service sends user notifications based on system events.

Responsibilities:

- Send order confirmation notifications
- Send payment failure notifications
- Send shipping updates
- Support email, SMS, or in-app notification simulation
- Consume events from other services

Owned data:

- Notification templates
- Notification delivery logs
- User notification preferences, if implemented

### 4.10 Reporting Service

The Reporting Service provides read-optimized admin reports.

Responsibilities:

- Consume events from order, payment, inventory, and shipping services
- Build reporting read models
- Provide dashboards for sales, orders, payments, and inventory alerts

Owned data:

- Sales summaries
- Product performance records
- Payment failure summaries
- Inventory alert views

## 5. Communication Strategy

### Synchronous Communication

Use REST APIs for direct operations where the caller needs an immediate response.

Examples:

- API Gateway to Catalog Service for product browsing
- API Gateway to Cart Service for cart updates
- Order Service to Inventory Service for stock reservation

### Asynchronous Communication

Use Kafka or RabbitMQ for business events and background workflows.

Examples:

- `OrderCreated`
- `InventoryReserved`
- `InventoryReservationFailed`
- `PaymentCompleted`
- `PaymentFailed`
- `OrderConfirmed`
- `ShipmentCreated`
- `NotificationRequested`

## 6. Checkout Saga

Checkout is the most important business workflow in this project. It should be designed as a saga because it crosses multiple services and cannot rely on one database transaction.

### Successful Flow

1. Customer submits checkout request.
2. Order Service creates an order with status `PENDING`.
3. Order Service requests stock reservation from Inventory Service.
4. Inventory Service reserves stock and emits `InventoryReserved`.
5. Order Service requests payment from Payment Service.
6. Payment Service completes payment and emits `PaymentCompleted`.
7. Order Service marks order as `CONFIRMED`.
8. Inventory Service finalizes reserved stock deduction.
9. Shipping Service creates shipment.
10. Notification Service sends confirmation.
11. Reporting Service updates sales views.

### Failure Scenarios

#### Inventory Not Available

- Inventory Service rejects reservation.
- Order Service marks order as `CANCELLED` or `FAILED`.
- Notification Service informs the customer.

#### Payment Failed

- Payment Service emits `PaymentFailed`.
- Order Service marks order as `CANCELLED` or `FAILED`.
- Inventory Service releases reserved stock.
- Notification Service informs the customer.

#### Shipping Creation Failed

- Order remains confirmed.
- Shipping Service retries shipment creation.
- Admin/support visibility is required.
- Notification may be delayed until shipment is created.

#### Notification Failed

- Order should not fail because notification delivery failed.
- Notification Service should retry delivery.
- Failed notification attempts should be logged.

## 7. Data Ownership Rules

- Each service owns its own database.
- No service may directly read or write another service's database.
- Services share data through APIs or events.
- Each service controls its own schema and migrations.
- Reporting Service may maintain duplicated read models built from events.

## 8. Suggested Databases

For learning simplicity, all services can use PostgreSQL with separate schemas or separate databases.

Recommended approach:

- Local development: PostgreSQL containers per service or one PostgreSQL instance with separate databases
- Enterprise-style target: independent database per service

Possible database ownership:

- Identity Service: PostgreSQL
- Catalog Service: PostgreSQL
- Cart Service: Redis or PostgreSQL
- Inventory Service: PostgreSQL
- Order Service: PostgreSQL
- Payment Service: PostgreSQL
- Shipping Service: PostgreSQL
- Notification Service: PostgreSQL
- Reporting Service: PostgreSQL or Elasticsearch, depending on reporting needs

## 9. Security Design

### Authentication

- Use JWT-based authentication.
- Identity Service issues tokens.
- API Gateway validates tokens before routing protected requests.

### Authorization

Use role-based access control.

Examples:

- Customers can manage only their own carts and orders.
- Admins can manage products and inventory.
- Support users can view orders but should not update product pricing.

### JWT Claims

Suggested claims:

- `sub`: User ID
- `email`: User email
- `roles`: User roles
- `iat`: Issued at
- `exp`: Expiration time

## 10. Observability

Enterprise microservices require observability from the beginning.

### Logging

- Use structured logs.
- Include correlation ID in every log.
- Avoid logging sensitive data such as passwords or payment details.

### Metrics

Track service and business metrics.

Examples:

- Request count
- Request latency
- Error rate
- Orders created
- Payments failed
- Inventory reservation failures
- Notification delivery failures

### Distributed Tracing

Use tracing to follow one request across services.

Recommended tools:

- OpenTelemetry
- Jaeger or Zipkin
- Micrometer Tracing

## 11. Reliability Patterns

Use the following patterns where appropriate:

- Timeouts for all service-to-service calls
- Retries for temporary failures
- Circuit breakers for unstable dependencies
- Idempotency keys for checkout and payment requests
- Dead-letter queues for failed event processing
- Outbox pattern for reliable event publishing
- Health checks for every service

## 12. API Design Guidelines

### General Rules

- Use clear resource-based URLs.
- Use request and response DTOs.
- Keep internal database entities separate from API models.
- Return consistent error responses.
- Version APIs if breaking changes are introduced.

### Example APIs

Catalog Service:

```text
GET    /products
GET    /products/{productId}
POST   /admin/products
PUT    /admin/products/{productId}
DELETE /admin/products/{productId}
```

Cart Service:

```text
GET    /cart
POST   /cart/items
PUT    /cart/items/{itemId}
DELETE /cart/items/{itemId}
DELETE /cart
```

Order Service:

```text
POST   /orders
GET    /orders
GET    /orders/{orderId}
POST   /orders/{orderId}/cancel
```

Inventory Service:

```text
GET    /admin/inventory
PUT    /admin/inventory/{productId}
POST   /inventory/reservations
POST   /inventory/reservations/{reservationId}/release
POST   /inventory/reservations/{reservationId}/confirm
```

## 13. Event Design Guidelines

Events should represent something that already happened.

Good event names:

- `OrderCreated`
- `InventoryReserved`
- `PaymentCompleted`
- `ShipmentCreated`

Avoid command-style event names:

- `CreateOrder`
- `ReserveInventory`
- `ProcessPayment`

### Example Event Envelope

```json
{
  "eventId": "uuid",
  "eventType": "OrderCreated",
  "eventVersion": 1,
  "occurredAt": "2026-01-01T10:00:00Z",
  "correlationId": "uuid",
  "source": "order-service",
  "payload": {
    "orderId": "uuid",
    "customerId": "uuid",
    "totalAmount": 1299.99
  }
}
```

## 14. Suggested Technology Stack

### Backend

- Java 21
- Spring Boot
- Spring Web
- Spring Security
- Spring Data JPA
- Spring Cloud Gateway
- Spring Cloud Config
- Resilience4j

### Messaging

- Kafka or RabbitMQ

### Database

- PostgreSQL
- Redis for cart/session/cache use cases, optional

### Documentation

- OpenAPI/Swagger
- Markdown architecture docs

### Observability

- OpenTelemetry
- Micrometer
- Prometheus
- Grafana
- Jaeger or Zipkin

### DevOps

- Docker
- Docker Compose
- GitHub Actions or another CI pipeline

### Testing

- JUnit
- Mockito
- Spring Boot Test
- Testcontainers
- Contract testing with Spring Cloud Contract or Pact, optional

## 15. Repository Structure

Suggested monorepo structure:

```text
microservices-101/
  api-gateway/
  identity-service/
  catalog-service/
  cart-service/
  inventory-service/
  order-service/
  payment-service/
  shipping-service/
  notification-service/
  reporting-service/
  docker-compose.yml
  docs/
    architecture.md
    services.md
    checkout-saga.md
    events.md
    security.md
    observability.md
    local-development.md
```

## 16. Planning Documents To Create

Before implementation, create these documents:

- `docs/architecture.md`: Overall system architecture and technical decisions
- `docs/services.md`: Service responsibilities, APIs, databases, and events
- `docs/checkout-saga.md`: Checkout success and failure workflows
- `docs/events.md`: Event names, producers, consumers, and payloads
- `docs/security.md`: Authentication, authorization, JWT, and role model
- `docs/observability.md`: Logging, metrics, tracing, and dashboards
- `docs/local-development.md`: How to run the system locally
- `docs/testing-strategy.md`: Unit, integration, contract, and end-to-end testing approach

## 17. Development Milestones

### Milestone 1: Planning

- Define services and ownership
- Define core workflows
- Define APIs and events
- Define database ownership
- Define security and observability strategy

### Milestone 2: Foundation

- Create monorepo structure
- Add API Gateway
- Add Identity Service
- Add Docker Compose
- Add common logging and correlation ID strategy

### Milestone 3: Product And Cart

- Build Catalog Service
- Build Cart Service
- Add customer product browsing and cart management

### Milestone 4: Checkout

- Build Order Service
- Build Inventory Service
- Build Payment Service
- Implement checkout saga
- Add compensation logic for failed inventory or payment

### Milestone 5: Post-Order Workflow

- Build Shipping Service
- Build Notification Service
- Publish and consume order lifecycle events

### Milestone 6: Admin And Reporting

- Build Reporting Service
- Add admin dashboards and read models
- Add product and inventory management APIs

### Milestone 7: Enterprise Readiness

- Add resilience patterns
- Add tracing and metrics
- Add integration tests
- Add contract tests
- Add CI pipeline
- Add production-like Docker Compose setup

## 18. Key Learning Outcomes

By completing this project, you should understand:

- How to choose service boundaries
- How services communicate in real systems
- Why each service should own its data
- How eventual consistency works
- How to design a saga
- How to handle failures across services
- How to secure APIs with JWT and roles
- How to observe a distributed system
- How to run microservices locally with Docker
- How enterprise teams document architecture before implementation

## 19. Initial Recommendation

Start with documentation and architecture decisions before writing service code. The checkout flow should be the main design focus because it exercises the most important microservice patterns: service coordination, consistency, events, failure handling, idempotency, and observability.

