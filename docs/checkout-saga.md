# Checkout Saga

## Purpose

Checkout crosses Order, Inventory, Payment, Shipping, Notification, and Reporting. It cannot be handled with one database transaction, so it should be modeled as a saga with compensation steps.

## Successful Flow

```text
1. Customer submits checkout request.
2. Order Service creates order with PENDING status.
3. Order Service requests inventory reservation.
4. Inventory Service reserves stock and emits InventoryReserved.
5. Order Service requests payment.
6. Payment Service completes payment and emits PaymentCompleted.
7. Order Service marks order as CONFIRMED.
8. Inventory Service confirms stock deduction.
9. Shipping Service creates shipment.
10. Notification Service sends confirmation.
11. Reporting Service updates sales views.
```

## Failure Flows

### Inventory Not Available

```text
InventoryReservationFailed
-> Order Service marks order CANCELLED or FAILED
-> Notification Service informs customer
-> Reporting Service records failed checkout
```

### Payment Failed

```text
PaymentFailed
-> Order Service marks order CANCELLED or FAILED
-> Inventory Service releases reserved stock
-> Notification Service informs customer
-> Reporting Service records failed payment
```

### Shipping Creation Failed

```text
ShipmentCreationFailed
-> Order remains CONFIRMED
-> Shipping Service retries
-> Support/Admin can view issue
-> Notification may be delayed
```

### Notification Failed

```text
NotificationFailed
-> Order remains unchanged
-> Notification Service retries
-> Delivery failure is logged
```

## Required Guarantees

- Checkout request must be idempotent.
- Payment request must be idempotent.
- Inventory reservation must not reserve more stock than available.
- Duplicate events must not corrupt state.
- Every status transition should be auditable.

