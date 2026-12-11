package com.odontogama.scheduling.patient.domain.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum PatientErrorCode {

    CPF_ALREADY_EXISTS("PATIENT_001", "cpf already exists"),
    PATIENT_NOT_FOUND("PATIENT_002", "patient not found");

    private final String code;
    private final String message;
}
