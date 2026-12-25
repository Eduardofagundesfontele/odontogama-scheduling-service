package com.odontogama.scheduling.appointment.domain.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum AppointmentErrorCode {

    PATIENT_NOT_FOUND("APPOINTMENT_001","patient not found"),
    TIME_SLOT_TAKEN("APPOINTMENT_002","time slot already taken"),
    INVALID_PERIOD("APPOINTMENT_003","end must be after start"),
    START_IN_THE_PAST("APPOINTMENT_004","start must be in the future"),
    PROFESSIONAL_NOT_FOUND("APPOINTMENT_005","professional not found"),
    PROFESSIONAL_LOOKUP_UNAVAILABLE("APPOINTMENT_005","could not verify the professional, try again later");

    private final String code;
    private final String message;
}

