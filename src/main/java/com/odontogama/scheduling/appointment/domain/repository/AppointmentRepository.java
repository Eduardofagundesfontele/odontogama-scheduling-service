package com.odontogama.scheduling.appointment.domain.repository;

import com.odontogama.scheduling.appointment.domain.model.Appointment;

public interface AppointmentRepository {

    Appointment save(Appointment appointment);
}
