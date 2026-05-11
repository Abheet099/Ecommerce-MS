# Observability

## Logging

Use structured logs in every service.

Every log should include:

- timestamp
- service name
- log level
- message
- correlationId
- userId when available and safe
- orderId when relevant

Do not log sensitive data.

## Correlation ID

The API Gateway should create or propagate a correlation ID. All services should pass it through REST calls, events, logs, and traces.

Header:

```text
X-Correlation-ID
```

## Metrics

Technical metrics:

- request count
- request latency
- error rate
- JVM memory
- database connection usage
- message consumer lag

Business metrics:

- orders created
- checkout success rate
- payments failed
- inventory reservation failures
- shipments created
- notification failures
- low stock product count

## Tracing

Use OpenTelemetry with Jaeger or Zipkin for distributed tracing.

Trace important flows:

- login
- add to cart
- checkout
- payment processing
- shipment creation

## Dashboards

Initial dashboards:

- Service health dashboard
- Checkout funnel dashboard
- Payment failure dashboard
- Inventory alert dashboard
- Order status dashboard

