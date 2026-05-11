# Testing Strategy

## Test Layers

### Unit Tests

Use unit tests for business rules.

Examples:

- order status transitions
- inventory reservation rules
- payment idempotency rules
- authorization checks

### Integration Tests

Use integration tests with database access.

Examples:

- create product
- update inventory
- create order
- persist payment attempt

### API Tests

Test controllers with request and response DTOs.

Examples:

- validation errors
- auth failures
- successful requests
- consistent error response shape

### Contract Tests

Use contract tests for service-to-service APIs and events once multiple services exist.

Tools:

- Spring Cloud Contract
- Pact

### End-To-End Tests

Test complete business workflows.

Critical workflows:

- customer checkout succeeds
- inventory unavailable cancels order
- payment failure releases inventory
- duplicate checkout request does not create duplicate order
- duplicate payment request does not double charge

## Tooling

- JUnit
- Mockito
- Spring Boot Test
- Testcontainers
- WireMock, if external service simulation is needed

## Minimum Test Coverage For First Release

- Happy path checkout
- Inventory failure checkout
- Payment failure checkout
- Admin product creation
- Admin stock update
- Customer order history

