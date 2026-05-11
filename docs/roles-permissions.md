# Roles And Permissions

## Roles

### Customer

Customers use the storefront.

Permissions:

- Register and log in
- View products
- Manage their own cart
- Place orders from their own cart
- View their own orders
- Track their own shipments

### Admin

Admins manage business operations.

Permissions:

- Manage products and categories
- Manage inventory stock
- View and manage orders
- View sales and inventory reports
- View payment and shipment status

### Support

Support users help customers with order issues.

Permissions:

- View customer orders
- View payment status
- View shipment status
- View notification history

Restrictions:

- Cannot update product pricing
- Cannot update inventory
- Cannot access password or credential data

## Authorization Rules

- Customers can only access resources they own.
- Admin-only APIs should be protected by role checks.
- Support users should have read-only access to operational order data.
- Services should enforce domain-level authorization, even if the gateway validates JWTs.

## JWT Claims

Recommended claims:

```json
{
  "sub": "user-id",
  "email": "user@example.com",
  "roles": ["CUSTOMER"],
  "iat": 1767225600,
  "exp": 1767229200
}
```

