# OdontoGama Scheduling Service
Patients and appointments for OdontoGama, a scheduling system for dental clinics. It does not log anyone in: it trusts the JWT issued by [odontogama-auth-service](https://github.com/Eduardofagundesfontele/odontogama-auth-service).

## Tech
- Java 21, Spring Boot 4
- Spring Security (validates the auth-service JWT)
- Spring Data JPA, PostgreSQL, Flyway
- MapStruct, Lombok, Bean Validation
- JUnit 5, Mockito, MockMvc

## Running locally
You need Java 21 and a PostgreSQL database called `odontogama_scheduling` on `localhost:5432` (user `postgres`). Flyway creates the tables on startup. The service runs on port `8081`.

Set these environment variables:

| Variable | What it is |
|---|---|
| `DB_PASSWORD` | password of the `postgres` user |
| `JWT_SECRET` | same key the auth-service uses to sign tokens |

Creating an appointment also needs the auth-service running, because it checks if the professional exists. The address is `auth.service.url` in `application.properties` (default `http://localhost:8080`).

Then run:

```
./gradlew bootRun
```

Tests:

```
./gradlew test
```

## Endpoints
Every request needs `Authorization: Bearer <token>` from the auth-service.

| Method | Path | Access |
|---|---|---|
| POST | `/patients` | ADMIN, RECEPTIONIST |
| GET | `/patients` | ADMIN, RECEPTIONIST |
| GET | `/patients/{id}` | ADMIN, RECEPTIONIST |
| POST | `/appointments` | ADMIN, RECEPTIONIST |
| GET | `/appointments?date=YYYY-MM-DD` | ADMIN, RECEPTIONIST |
| GET | `/appointments/me?date=YYYY-MM-DD` | PROFESSIONAL (only their own appointments) |

## Errors
Errors use the same body as the auth-service:

```json
{"timestamp":"...","status":409,"code":"PATIENT_001","message":"cpf already exists","path":"/patients"}
```

| Status | When |
|---|---|
| 400 | invalid fields (`errors` lists each field), invalid appointment time, or missing/invalid query param |
| 401 | missing or invalid token |
| 403 | role not allowed |
| 404 | patient or professional not found |
| 409 | CPF already registered or time slot already taken |
| 503 | auth-service down or too slow, so the professional could not be checked |

## Decisions
Architecture decisions are in [docs/adr](docs/adr).
