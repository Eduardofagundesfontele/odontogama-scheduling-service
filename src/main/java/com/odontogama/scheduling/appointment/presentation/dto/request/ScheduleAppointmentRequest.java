package com.odontogama.scheduling.appointment.presentation.dto.request;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record ScheduleAppointmentRequest(
        @NotNull
        Long patientId,

        @NotNull
        Long professionalId,

        @NotNull @Future
        LocalDateTime startAt,

        @NotNull @Future
        LocalDateTime endAt) {
}
