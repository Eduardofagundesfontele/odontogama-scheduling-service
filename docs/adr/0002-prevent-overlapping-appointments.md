# 2. Prevent overlapping appointments in the database

Date: 2026-12-15
Status: Accepted

## Context

A dentist cannot have two appointments at the same time.

`ScheduleAppointmentUseCase` calls `existsOverlap` before saving, but there is a gap between the check and the save. Two requests at the same moment can both see the slot as free, and both would be saved.

## Decision

Keep the check in the use case and add an exclusion constraint in PostgreSQL (`appointment_no_overlap`, migration V3). It rejects a row with the same `professional_id` and an overlapping time range.

- The check handles the normal case and returns 409 with `APPOINTMENT_002`.
- The constraint handles simultaneous requests.

A `UNIQUE (professional_id, start_at)` was not enough: it only blocks appointments that start at the same time, so 10:00-10:30 and 10:15-10:45 would both be accepted.

## Consequences

Good:
- The schedule is never saved with two overlapping appointments for the same dentist.
- Back-to-back appointments work, because the end time is not part of the range.

Trade-offs:
- When the constraint rejects a request, the API returns 500 instead of 409. The clinic has one receptionist, so this should be rare. If that changes, `JpaAppointmentRepositoryAdapter` can translate the error.


