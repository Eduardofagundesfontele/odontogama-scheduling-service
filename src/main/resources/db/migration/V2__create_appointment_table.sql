CREATE TABLE appointment(
                            ID BIGSERIAL PRIMARY KEY,

                            PATIENT_ID BIGINT NOT NULL REFERENCES patient(ID),

                            PROFESSIONAL_ID BIGINT NOT NULL,

                            START_AT TIMESTAMP NOT NULL,

                            END_AT TIMESTAMP NOT NULL,

                            STATUS VARCHAR(20) NOT NULL,

                            CREATED_AT TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_appointment_professional_start ON appointment(PROFESSIONAL_ID, START_AT);