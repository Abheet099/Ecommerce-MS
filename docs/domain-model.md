# Domain Model

## Core Concepts

- User: a person who can authenticate and act in the system.
- Role: permission grouping such as CUSTOMER, ADMIN, or SUPPORT.
- Product: sellable item in the catalog.
- Category: product grouping.
- Cart: customer shopping basket before checkout.
- CartItem: product and quantity inside a cart.
- Order: customer purchase request and lifecycle root.
- OrderItem: product snapshot and quantity inside an order.
- InventoryStock: available stock for a product.
- InventoryReservation: temporary hold on stock during checkout.
- Payment: payment transaction for an order.
- PaymentAttempt: record of each payment attempt.
- Shipment: delivery record for a confirmed order.
- Notification: message requested or sent to a user.
- ReportReadModel: read-optimized business view built from events.

## Aggregate Ownership

```text
Identity Service    -> User, Role, Credential
Catalog Service     -> Product, Category, ProductAttribute
Cart Service        -> Cart, CartItem
Order Service       -> Order, OrderItem, OrderStatusHistory
Inventory Service   -> InventoryStock, InventoryReservation, InventoryTransaction
Payment Service     -> Payment, PaymentAttempt, Refund
Shipping Service    -> Shipment, ShipmentTrackingHistory
Notification Service -> NotificationTemplate, NotificationDeliveryLog
Reporting Service   -> SalesSummary, ProductPerformance, InventoryAlert
```

## Important Modeling Rules

- Order items should store product name and price snapshots.
- Inventory reservation should have an expiration time.
- Payment requests should use idempotency keys.
- Order status changes should be recorded in history.
- Reporting models can duplicate data from events.

