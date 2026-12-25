package com.odontogama.scheduling.appointment.application.usecase;

import com.odontogama.scheduling.appointment.application.port.PatientLookupPort;
import com.odontogama.scheduling.appointment.application.port.ProfessionalLookupPort;
import com.odontogama.scheduling.appointment.domain.exception.AppointmentErrorCode;
import com.odontogama.scheduling.appointment.domain.exception.AppointmentException;
import com.odontogama.scheduling.appointment.domain.model.Appointment;
import com.odontogama.scheduling.appointment.domain.repository.AppointmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ScheduleAppointmentUseCase {

    private final AppointmentRepository appointmentRepository;

    private final PatientLookupPort patientLookupPort;

    private final ProfessionalLookupPort professionalLookupPort;

    public Appointment execute(Long patientId,
                               Long professionalId,
                               LocalDateTime startAt,
                               LocalDateTime endAt){

        if (!patientLookupPort.existsById(patientId)) {
            throw new AppointmentException(AppointmentErrorCode.PATIENT_NOT_FOUND);
        }

        Appointment appointment = Appointment.create(patientId, professionalId, startAt, endAt);

        if (appointmentRepository.existsOverlap(professionalId,startAt,endAt)){
            throw new AppointmentException(AppointmentErrorCode.TIME_SLOT_TAKEN);
        }

        if (!professionalLookupPort.existsById(professionalId)){
            throw new AppointmentException(AppointmentErrorCode.PROFESSIONAL_NOT_FOUND);
        }

        return appointmentRepository.save(appointment);
    }
}

