package com.odontogama.scheduling.appointment.presentation.mapper;

import com.odontogama.scheduling.appointment.domain.model.Appointment;
import com.odontogama.scheduling.appointment.presentation.dto.response.AppointmentResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AppointmentPresentationMapper {

    AppointmentResponse toResponse(Appointment appointment);
}
