package com.odontogama.scheduling.patient.domain.exception;

import lombok.Getter;

@Getter
public class PatientException extends RuntimeException{

    private final PatientErrorCode errorCode;

    public PatientException(PatientErrorCode errorCode) {
        super(errorCode.getMessage());
        this.errorCode = errorCode;
    }

}
