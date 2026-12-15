CREATE EXTENSION IF NOT EXISTS btree_gist;

ALTER TABLE appointment
    ADD CONSTRAINT appointment_no_overlap
    EXCLUDE USING gist (
        professional_id WITH =,
        tsrange(start_at, end_at) WITH &&
    );