package com.odontogama.scheduling.shared.presentation.exception;

import com.odontogama.scheduling.patient.domain.exception.PatientErrorCode;
import com.odontogama.scheduling.patient.domain.exception.PatientException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.odontogama.scheduling.shared.presentation.dto.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.List;
import com.odontogama.scheduling.appointment.domain.exception.AppointmentErrorCode;
import com.odontogama.scheduling.appointment.domain.exception.AppointmentException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException exception,
                                                          HttpServletRequest request) {
        List<ErrorResponse.FieldError> errors = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> new ErrorResponse.FieldError(error.getField(), error.getDefaultMessage()))
                .toList();

        ErrorResponse response = new ErrorResponse(
                Instant.now(),
                HttpStatus.BAD_REQUEST.value(),
                "VALIDATION_ERROR",
                "Validation failed",
                request.getRequestURI(),
                errors);

        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler({MissingServletRequestParameterException.class, MethodArgumentTypeMismatchException.class})
    public ResponseEntity<ErrorResponse> handleInvalidParameter(Exception exception, HttpServletRequest request) {
        ErrorResponse response = new ErrorResponse(
                Instant.now(),
                HttpStatus.BAD_REQUEST.value(),
                "VALIDATION_ERROR",
                "Invalid or missing request parameter",
                request.getRequestURI(),
                null);

        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(PatientException.class)
    public ResponseEntity<ErrorResponse> handlePatientException(PatientException exception, HttpServletRequest request) {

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
            case PATIENT_NOT_FOUND -> HttpStatus.NOT_FOUND;

        };
    }
    @ExceptionHandler(AppointmentException.class)
    public ResponseEntity<ErrorResponse> handleAppointmentException(AppointmentException exception,
                                                                    HttpServletRequest request) {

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

    private HttpStatus resolveStatus(AppointmentErrorCode errorCode) {
        return switch (errorCode) {
            case PATIENT_NOT_FOUND,PROFESSIONAL_NOT_FOUND-> HttpStatus.NOT_FOUND;
            case TIME_SLOT_TAKEN -> HttpStatus.CONFLICT;
            case INVALID_PERIOD,START_IN_THE_PAST -> HttpStatus.BAD_REQUEST;
            case PROFESSIONAL_LOOKUP_UNAVAILABLE -> HttpStatus.SERVICE_UNAVAILABLE;
        };
    }
}
