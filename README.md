# Ecommerce-MS
An ecommerce platform built on MS with AI chatbot

## Current Foundation

This repository is being built as an enterprise-style e-commerce microservices platform. Planning documents live in `docs/`.

Initial services:

- `identity-service`: registration and login foundation
- `api-gateway`: gateway route foundation

## Build And Test

```bash
mvn test
```

## Run Locally

Start local infrastructure:

```bash
docker compose up -d
```

Run the identity service:

```bash
mvn -pl identity-service spring-boot:run
```

The identity service uses PostgreSQL through these environment variables:

```text
IDENTITY_DB_URL
IDENTITY_DB_USERNAME
IDENTITY_DB_PASSWORD
```

The defaults match `docker-compose.yml`.

JWT settings:

```text
JWT_ISSUER
JWT_SECRET
JWT_ACCESS_TOKEN_TTL
```

For local development, defaults are provided. In any shared or production-like environment, set `JWT_SECRET` externally and keep it private.

Run the API gateway:

```bash
mvn -pl api-gateway spring-boot:run
```

Local ports:

- API Gateway: `http://localhost:8080`
- Identity Service: `http://localhost:8081`
