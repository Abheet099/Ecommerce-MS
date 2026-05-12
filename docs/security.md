# Security

## Authentication

Use JWT-based authentication issued by Identity Service.

Flow:

```text
1. User logs in through Identity Service.
2. Identity Service validates credentials.
3. Identity Service returns JWT.
4. Client sends JWT to API Gateway.
5. API Gateway validates JWT before routing.
6. Services enforce role and ownership checks.
```

## Authorization

Use role-based access control:

- CUSTOMER
- ADMIN
- SUPPORT

Resource ownership rules still matter. A CUSTOMER role alone does not allow access to another customer's cart or order.

## Passwords

- Store only salted password hashes.
- Never log passwords.
- Never return credentials in API responses.

## Tokens

Recommended JWT claims:

- sub
- email
- roles
- iat
- exp

Refresh tokens can be added after the first working auth flow.

Access tokens should be signed by Identity Service. The signing secret must come from external configuration in shared or production-like environments.

## Logging Safety

Do not log:

- Passwords
- Full JWTs
- Payment details
- Personal data beyond what is necessary for debugging

## Service-To-Service Security

For local development, internal services can trust gateway-routed traffic. A future production design should add service-to-service authentication with mTLS or signed internal tokens.
