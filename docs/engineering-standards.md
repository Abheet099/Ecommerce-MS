# Engineering Standards

## Code Structure Expectation

The codebase should be structured to an industry-grade standard. The goal is not only to make features work, but to keep the system understandable, maintainable, testable, and ready for real-world extension.

## Principles

- Keep each service focused on one business capability.
- Separate API models, domain models, persistence entities, and infrastructure code.
- Do not put business logic in controllers.
- Keep database access behind repositories or persistence adapters.
- Use DTOs for external API requests and responses.
- Use clear package boundaries inside each service.
- Prefer explicit business names over generic utility-style names.
- Keep configuration externalized through environment variables and profiles.
- Add tests for business rules and important failure paths.
- Avoid cross-service database access.
- Keep common code minimal; do not create a shared library unless duplication becomes meaningful.

## Suggested Service Package Structure

```text
service-name/
  src/main/java/.../servicename/
    api/
      controller/
      request/
      response/
    application/
      service/
      command/
      query/
    domain/
      model/
      event/
      exception/
    infrastructure/
      persistence/
      messaging/
      config/
      client/
    common/
      error/
      logging/
```

## Layer Responsibilities

- `api`: HTTP controllers, request DTOs, response DTOs, validation annotations.
- `application`: use cases, orchestration, transaction boundaries.
- `domain`: core business rules, domain models, domain events, domain exceptions.
- `infrastructure`: database, messaging, external clients, framework configuration.
- `common`: only service-local shared concerns such as error handling and logging helpers.

## Review Checklist

Before considering a feature complete:

- Controllers are thin.
- Business rules are tested.
- API errors are consistent.
- Logs include correlation IDs.
- Sensitive data is not logged.
- Idempotency is handled where needed.
- Database changes are covered by migrations.
- New events are documented in `docs/events.md`.
- New APIs are documented in `docs/api-contracts.md`.

