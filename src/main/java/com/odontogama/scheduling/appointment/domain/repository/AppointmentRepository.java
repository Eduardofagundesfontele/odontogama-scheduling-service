package com.odontogama.scheduling.appointment.domain.repository;

import com.odontogama.scheduling.appointment.domain.model.Appointment;

import java.time.LocalDateTime;

public interface AppointmentRepository {

    Appointment save(Appointment appointment);

    boolean existsOverlap (Long professionalId, LocalDateTime startAt, LocalDateTime endAt);
}
