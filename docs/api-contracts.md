# API Contracts

## API Rules

- Use resource-based URLs.
- Use request and response DTOs.
- Do not expose database entities.
- Return consistent error responses.
- Require authentication for protected APIs.
- Use idempotency keys for checkout and payment.

## Error Response Shape

```json
{
  "timestamp": "2026-01-01T10:00:00Z",
  "status": 400,
  "error": "Bad Request",
  "code": "VALIDATION_FAILED",
  "message": "Quantity must be greater than zero",
  "correlationId": "uuid"
}
```

## Catalog Service

```text
GET    /products
GET    /products/{productId}
POST   /admin/products
PUT    /admin/products/{productId}
DELETE /admin/products/{productId}
```

## Cart Service

```text
GET    /cart
POST   /cart/items
PUT    /cart/items/{itemId}
DELETE /cart/items/{itemId}
DELETE /cart
```

## Order Service

```text
POST   /orders
GET    /orders
GET    /orders/{orderId}
POST   /orders/{orderId}/cancel
```

Checkout request headers:

```text
Authorization: Bearer <jwt>
Idempotency-Key: <unique-client-generated-key>
```

## Inventory Service

```text
GET    /admin/inventory
PUT    /admin/inventory/{productId}
POST   /inventory/reservations
POST   /inventory/reservations/{reservationId}/release
POST   /inventory/reservations/{reservationId}/confirm
```

## Payment Service

```text
POST   /payments
GET    /payments/{paymentId}
POST   /payments/{paymentId}/refund
```

## Shipping Service

```text
POST   /shipments
GET    /shipments/{shipmentId}
GET    /orders/{orderId}/shipment
```

