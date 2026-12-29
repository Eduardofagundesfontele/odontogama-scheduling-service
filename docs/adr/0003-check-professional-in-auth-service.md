# 3. Check the professional in the auth-service

Date: 2026-12-25
Status: Accepted

## Context

Professionals are users of the auth-service. The scheduling database only stores `professional_id`, so an appointment could be saved for a professional that does not exist.

A foreign key is not possible, because each service has its own database.

## Decision

Before saving, `ScheduleAppointmentUseCase` asks `ProfessionalLookupPort`. The adapter calls `GET /users/professionals` in the auth-service with the caller's JWT and looks for the id in the list.

- Unknown professional returns 404 with `APPOINTMENT_005`.
- If the auth-service is down or too slow, the API returns 503 with `APPOINTMENT_006` and nothing is saved. Timeouts are 2s to connect and 3s to read.

I reused the existing endpoint instead of adding a new one to look up a professional by id. A clinic has few dentists, so the list is small.

## Consequences

Good:
- New appointments always point to an active professional.
- The use case does not know about HTTP, so its tests use a mock of the port.
- A slow auth-service does not hold scheduling requests forever.

Trade-offs:
- No appointment can be created while the auth-service is down. Listing appointments still works.
- Every new appointment loads the whole list. If it grows, a lookup by id is better.