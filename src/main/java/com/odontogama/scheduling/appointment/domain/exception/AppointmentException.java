package com.odontogama.scheduling.appointment.domain.exception;

import lombok.Getter;

@Getter
public class AppointmentException extends RuntimeException{

    private final AppointmentErrorCode errorCode;

    public AppointmentException (AppointmentErrorCode errorCode) {
        super(errorCode.getMessage());
        this.errorCode = errorCode;
    }

}
