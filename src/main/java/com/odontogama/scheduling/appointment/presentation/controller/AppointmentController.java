package com.odontogama.scheduling.appointment.presentation.controller;

import com.odontogama.scheduling.appointment.application.usecase.ScheduleAppointmentUseCase;
import com.odontogama.scheduling.appointment.domain.model.Appointment;
import com.odontogama.scheduling.appointment.presentation.dto.request.ScheduleAppointmentRequest;
import com.odontogama.scheduling.appointment.presentation.dto.response.AppointmentResponse;
import com.odontogama.scheduling.appointment.presentation.mapper.AppointmentPresentationMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentPresentationMapper mapper;
    private final ScheduleAppointmentUseCase scheduleAppointmentUseCase;

    @PostMapping
    public ResponseEntity<AppointmentResponse> schedule(@Valid @RequestBody ScheduleAppointmentRequest request){
        Appointment appointment = scheduleAppointmentUseCase.execute(
                request.patientId(),
                request.professionalId(),
                request.startAt(),
                request.endAt()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponse(appointment));

    }

}
