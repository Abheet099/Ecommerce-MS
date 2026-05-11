# Data Ownership

## Rules

- Each service owns its own database or schema.
- Services must not directly read or write another service's database.
- Data sharing happens through APIs or events.
- Reporting service can duplicate data into read models.
- Schema migrations are owned by the service that owns the data.

## Local Development Database Plan

Use one PostgreSQL instance with separate databases or schemas:

```text
identity_db
catalog_db
cart_db
order_db
inventory_db
payment_db
shipping_db
notification_db
reporting_db
```

## Service Data Ownership

| Service | Owned Data |
| --- | --- |
| Identity | Users, roles, credentials |
| Catalog | Products, categories, product attributes |
| Cart | Carts, cart items |
| Order | Orders, order items, status history |
| Inventory | Stock records, reservations, inventory transactions |
| Payment | Payments, payment attempts, refunds |
| Shipping | Shipments, tracking history |
| Notification | Templates, delivery logs, preferences |
| Reporting | Sales summaries, product performance, inventory alerts |

## Consistency Expectations

- Order lifecycle is strongly consistent inside Order Service.
- Inventory stock and reservations are strongly consistent inside Inventory Service.
- Payment state is strongly consistent inside Payment Service.
- Reporting is eventually consistent.
- Notifications are eventually consistent.

