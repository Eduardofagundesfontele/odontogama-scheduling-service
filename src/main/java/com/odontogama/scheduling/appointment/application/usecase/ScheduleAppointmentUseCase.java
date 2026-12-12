package com.odontogama.scheduling.appointment.application.usecase;

import com.odontogama.scheduling.appointment.domain.model.Appointment;
import com.odontogama.scheduling.appointment.domain.repository.AppointmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ScheduleAppointmentUseCase {

    private final AppointmentRepository appointmentRepository;

    public Appointment execute(Long patientId,
                               Long professionalId,
                               LocalDateTime startAt,
                               LocalDateTime endAt){

        Appointment appointment = Appointment.create(patientId, professionalId, startAt, endAt);

        return appointmentRepository.save(appointment);

    }

}
