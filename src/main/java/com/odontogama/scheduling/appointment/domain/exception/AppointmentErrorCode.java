package com.odontogama.scheduling.appointment.domain.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum AppointmentErrorCode {

    PATIENT_NOT_FOUND("APPOINTMENT_001","patient not found"),
    TIME_SLOT_TAKEN("APPOINTMENT_002","time slot already taken"),
    INVALID_PERIOD("APPOINTMENT_003","end must be after start");

    private final String code;
    private final String message;
}

