package com.odontogama.scheduling.appointment.domain.model;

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

    private static void validate(LocalDateTime startAt, LocalDateTime endAt) {

        if (startAt.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Start must be in the future");
        }

        if (!endAt.isAfter(startAt)) {
            throw new IllegalArgumentException("End must be after start");
        }


    }
}
