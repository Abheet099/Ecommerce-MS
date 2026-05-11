# Events

## Event Rules

- Events describe facts that already happened.
- Event names should be past tense.
- Events must include correlation ID.
- Events should be versioned.
- Consumers must be idempotent.

## Event Envelope

```json
{
  "eventId": "uuid",
  "eventType": "OrderCreated",
  "eventVersion": 1,
  "occurredAt": "2026-01-01T10:00:00Z",
  "correlationId": "uuid",
  "source": "order-service",
  "payload": {}
}
```

## Initial Event Catalog

| Event | Producer | Consumers |
| --- | --- | --- |
| UserRegistered | Identity Service | Notification Service, Reporting Service |
| ProductCreated | Catalog Service | Reporting Service |
| ProductUpdated | Catalog Service | Reporting Service |
| OrderCreated | Order Service | Inventory Service, Reporting Service |
| InventoryReserved | Inventory Service | Order Service, Reporting Service |
| InventoryReservationFailed | Inventory Service | Order Service, Notification Service, Reporting Service |
| PaymentRequested | Order Service | Payment Service |
| PaymentCompleted | Payment Service | Order Service, Reporting Service |
| PaymentFailed | Payment Service | Order Service, Notification Service, Reporting Service |
| OrderConfirmed | Order Service | Inventory Service, Shipping Service, Notification Service, Reporting Service |
| OrderCancelled | Order Service | Inventory Service, Notification Service, Reporting Service |
| ShipmentCreated | Shipping Service | Order Service, Notification Service, Reporting Service |
| ShipmentCreationFailed | Shipping Service | Notification Service, Reporting Service |
| NotificationSent | Notification Service | Reporting Service |
| NotificationFailed | Notification Service | Reporting Service |

## Naming Guidance

Good event names:

```text
OrderCreated
InventoryReserved
PaymentCompleted
ShipmentCreated
```

Avoid command-style names:

```text
CreateOrder
ReserveInventory
ProcessPayment
```

