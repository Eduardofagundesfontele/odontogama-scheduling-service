package com.odontogama.scheduling.appointment.domain.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum AppointmentErrorCode {

    PATIENT_NOT_FOUND("APPOINTMENT_001","patient not found");

    private final String code;
    private final String message;
}

