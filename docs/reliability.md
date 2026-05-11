# Reliability

## Goals

- Prevent duplicate orders, reservations, and payments.
- Keep checkout recoverable after partial failure.
- Avoid one dependency failure taking down the whole system.
- Preserve events reliably.

## Patterns

### Timeouts

Every service-to-service call should have a timeout.

### Retries

Use retries only for temporary failures and idempotent operations.

### Circuit Breakers

Use circuit breakers around unstable dependencies such as payment, shipping, and notification integrations.

### Idempotency

Required for:

- Checkout requests
- Payment requests
- Inventory reservation requests
- Event consumers

### Outbox Pattern

When a service changes its database and publishes an event, store the event in an outbox table in the same database transaction. A background publisher sends the event to the broker.

### Dead-Letter Queue

Events that repeatedly fail should move to a dead-letter queue for investigation.

### Health Checks

Each service should expose:

```text
/actuator/health
/actuator/metrics
```

## Critical Failure Rules

- Payment failure releases inventory.
- Notification failure does not fail the order.
- Shipping creation failure does not cancel a paid order.
- Duplicate payment requests must not double charge.
- Duplicate inventory requests must not double reserve stock.

