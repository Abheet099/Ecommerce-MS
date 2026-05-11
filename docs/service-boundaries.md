# Service Boundaries

## Boundary Principle

Each service owns a business capability and its own data. Services communicate through APIs and events, not through shared database tables.

## Services

### API Gateway

Responsibilities:

- Route external requests to internal services
- Validate authentication tokens
- Apply rate limits
- Propagate correlation IDs

The gateway should not contain business logic.

### Identity Service

Responsibilities:

- Register users
- Authenticate users
- Issue JWTs
- Manage roles and credentials

Owned data:

- Users
- Roles
- Credentials
- Refresh tokens, if used

### Catalog Service

Responsibilities:

- Manage products and categories
- Expose product listing and detail APIs
- Support search and filtering

Owned data:

- Products
- Categories
- Product attributes
- Product image references

### Cart Service

Responsibilities:

- Add, update, remove, and clear cart items
- Validate cart contents before checkout

Owned data:

- Carts
- Cart items

### Order Service

Responsibilities:

- Create orders
- Track order status
- Coordinate checkout saga
- Publish order lifecycle events

Owned data:

- Orders
- Order items
- Order status history

### Inventory Service

Responsibilities:

- Track stock
- Reserve stock during checkout
- Release reservations after failure
- Confirm stock deduction after successful payment

Owned data:

- Stock records
- Reservations
- Inventory transactions

### Payment Service

Responsibilities:

- Simulate payment processing
- Support payment success and failure
- Support refunds
- Handle idempotent requests

Owned data:

- Payments
- Payment attempts
- Refunds

### Shipping Service

Responsibilities:

- Create shipments for confirmed orders
- Track shipment status
- Simulate carrier integration

Owned data:

- Shipments
- Tracking history
- Carrier references

### Notification Service

Responsibilities:

- Send simulated email, SMS, or in-app notifications
- Retry failed deliveries
- Log delivery attempts

Owned data:

- Notification templates
- Delivery logs
- Notification preferences

### Reporting Service

Responsibilities:

- Consume business events
- Build admin read models
- Provide sales, order, payment, and inventory reports

Owned data:

- Sales summaries
- Product performance records
- Payment failure summaries
- Inventory alert views

