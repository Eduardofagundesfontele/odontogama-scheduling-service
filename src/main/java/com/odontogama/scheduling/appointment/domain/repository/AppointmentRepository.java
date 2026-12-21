package com.odontogama.scheduling.appointment.domain.repository;

import com.odontogama.scheduling.appointment.domain.model.Appointment;

import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentRepository {

    Appointment save(Appointment appointment);
    boolean existsOverlap (Long professionalId, LocalDateTime startAt, LocalDateTime endAt);

    List<Appointment> findByPeriod(LocalDateTime start, LocalDateTime end);

    List<Appointment> findByProfessionalAndPeriod(Long professionalId, LocalDateTime start, LocalDateTime end);
}
