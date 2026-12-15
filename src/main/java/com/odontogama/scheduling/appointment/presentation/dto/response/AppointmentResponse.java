package com.odontogama.scheduling.appointment.presentation.dto.response;

import com.odontogama.scheduling.appointment.domain.model.AppointmentStatus;

import java.time.LocalDateTime;

public record AppointmentResponse(
        Long id,
        Long patientId,
        Long professionalId,
        LocalDateTime startAt,
        LocalDateTime endAt,
        AppointmentStatus status
) {
}
