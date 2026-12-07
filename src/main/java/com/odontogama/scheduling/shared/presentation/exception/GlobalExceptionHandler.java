package com.odontogama.scheduling.shared.presentation.exception;

import com.odontogama.scheduling.patient.domain.exception.PatientErrorCode;
import com.odontogama.scheduling.patient.domain.exception.PatientException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.odontogama.scheduling.shared.presentation.dto.ErrorResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(PatientException.class)
    public ResponseEntity<ErrorResponse> handlePatientException(PatientException exception, HttpServletRequest request){

        HttpStatus status = resolveStatus(exception.getErrorCode());

        ErrorResponse response = new ErrorResponse(
                Instant.now(),
                status.value(),
                exception.getErrorCode().getCode(),
                exception.getErrorCode().getMessage(),
                request.getRequestURI(),
                null);

        return ResponseEntity.status(status).body(response);

    }

    private HttpStatus resolveStatus(PatientErrorCode errorCode) {
        return switch (errorCode) {
            case CPF_ALREADY_EXISTS -> HttpStatus.CONFLICT;
        };
}}
