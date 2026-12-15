package com.odontogama.scheduling.appointment.domain.model;

import com.odontogama.scheduling.appointment.domain.exception.AppointmentErrorCode;
import com.odontogama.scheduling.appointment.domain.exception.AppointmentException;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class Appointment {

    private Long id;
    private Long patientId;
    private Long professionalId;
    private LocalDateTime startAt;
    private LocalDateTime endAt;
    private AppointmentStatus status;
    private LocalDateTime createdAt;

    private Appointment(Long patientId, Long professionalId, LocalDateTime startAt, LocalDateTime endAt) {
        this.patientId = patientId;
        this.professionalId = professionalId;
        this.startAt = startAt;
        this.endAt = endAt;
        this.status = AppointmentStatus.SCHEDULED;
    }

    public static Appointment create(
            Long patientId,
            Long professionalId,
            LocalDateTime startAt,
            LocalDateTime endAt) {

        validate(startAt, endAt);

        return new Appointment(
                patientId, professionalId, startAt, endAt);
    }

    public static Appointment reconstruct(Long id, Long patientId,
                                          Long professionalId,
                                          LocalDateTime startAt,
                                          LocalDateTime endAt,
                                          AppointmentStatus status,
                                          LocalDateTime createdAt) {

        Appointment appointment = new Appointment(patientId, professionalId, startAt, endAt);
        appointment.id = id;
        appointment.status = status;
        appointment.createdAt = createdAt;

        return appointment;
    }

    private static void validate(LocalDateTime startAt, LocalDateTime endAt) {

        if (startAt.isBefore(LocalDateTime.now())) {
            throw new AppointmentException(AppointmentErrorCode.START_IN_THE_PAST);
        }

        if (!endAt.isAfter(startAt)) {
            throw new AppointmentException(AppointmentErrorCode.INVALID_PERIOD);
        }


    }
}
