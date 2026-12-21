package com.odontogama.scheduling.appointment.presentation.controller;

import com.odontogama.scheduling.appointment.application.usecase.ListAppointmentsByDateUseCase;
import com.odontogama.scheduling.appointment.application.usecase.ListMyAppointmentsUseCase;
import com.odontogama.scheduling.appointment.application.usecase.ScheduleAppointmentUseCase;
import com.odontogama.scheduling.appointment.domain.model.Appointment;
import com.odontogama.scheduling.appointment.presentation.dto.request.ScheduleAppointmentRequest;
import com.odontogama.scheduling.appointment.presentation.dto.response.AppointmentResponse;
import com.odontogama.scheduling.appointment.presentation.mapper.AppointmentPresentationMapper;
import com.odontogama.scheduling.infrastructure.security.AuthenticatedUser;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentPresentationMapper mapper;
    private final ScheduleAppointmentUseCase scheduleAppointmentUseCase;
    private final ListAppointmentsByDateUseCase listAppointmentsByDateUseCase;
    private final ListMyAppointmentsUseCase listMyAppointmentsUseCase;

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

    @GetMapping
    public ResponseEntity<List<AppointmentResponse>> listByDate(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {

        List<Appointment> appointments = listAppointmentsByDateUseCase.execute(date);

        return ResponseEntity.ok(mapper.toResponseList(appointments));
    }

    @GetMapping("/me")
    public ResponseEntity<List<AppointmentResponse>> listMine(@AuthenticationPrincipal AuthenticatedUser user,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {

        List<Appointment> appointments = listMyAppointmentsUseCase.execute(user.id(), date);

        return ResponseEntity.ok(mapper.toResponseList(appointments));
    }

}
