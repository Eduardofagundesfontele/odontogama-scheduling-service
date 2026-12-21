package com.odontogama.scheduling.appointment.application.usecase;

import com.odontogama.scheduling.appointment.domain.model.Appointment;
import com.odontogama.scheduling.appointment.domain.repository.AppointmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ListMyAppointmentsUseCase {

    private final AppointmentRepository appointmentRepository;

    public List<Appointment> execute(Long professionalId, LocalDate date) {
        LocalDateTime start = date.atStartOfDay();
        LocalDateTime end = date.plusDays(1).atStartOfDay();

        return appointmentRepository.findByProfessionalAndPeriod(professionalId, start, end);
    }
}
