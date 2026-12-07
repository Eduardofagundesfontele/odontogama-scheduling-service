# 1. Standard error response

Date: 2026-12-07
Status: Accepted

## Context

`POST /patients` can fail in two ways: invalid fields (`@Valid`) or a business rule in the use case (CPF already registered).

Without a handler, `PatientException` was not caught and the API returned 500. Validation errors came back in Spring's default body, which is different from the one the auth-service uses. The front end would have to read two formats.

## Decision

Add a `GlobalExceptionHandler` (`@RestControllerAdvice`) and an `ErrorResponse` record in `shared/presentation`, so every module can use them.

- `MethodArgumentNotValidException` returns 400 with `code = VALIDATION_ERROR` and a list of field errors.
- `PatientException` returns the status for its error code (`CPF_ALREADY_EXISTS` returns 409). The mapping is a `switch` with no `default`, so a new error code fails to compile until it gets a status.
- The body has the same fields as the auth-service: `timestamp`, `status`, `code`, `message`, `path`, `errors`. Null fields are left out.

401 and 403 are not handled here, because they happen in the security filters before the controller.

## Consequences

Good:
- The front end reads one error format from both services.
- A duplicate CPF returns 409 instead of 500.
- The domain does not know about HTTP; the status lives in the handler.

Trade-offs:
- `ErrorResponse` is copied in two services. If the format changes, both must change. A shared library would fix this, but it is too much for two services right now.
- No catch-all `Exception` handler. Unknown errors still return Spring's default 500. This was on purpose: in the auth-service a catch-all turned a 404 into a 500.
