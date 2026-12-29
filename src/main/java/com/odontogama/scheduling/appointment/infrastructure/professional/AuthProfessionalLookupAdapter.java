package com.odontogama.scheduling.appointment.infrastructure.professional;

import com.odontogama.scheduling.appointment.application.port.ProfessionalLookupPort;
import com.odontogama.scheduling.appointment.domain.exception.AppointmentErrorCode;
import com.odontogama.scheduling.appointment.domain.exception.AppointmentException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.util.Arrays;

@Component
@RequiredArgsConstructor
public class AuthProfessionalLookupAdapter implements ProfessionalLookupPort {

    private final RestClient authRestClient;

    private final HttpServletRequest request;

    @Override
    public boolean existsById(Long professionalId) {
        try {
            ProfessionalResponse[] professionals = authRestClient.get()
                    .uri("/users/professionals")
                    .header("Authorization", request.getHeader("Authorization"))
                    .retrieve()
                    .body(ProfessionalResponse[].class);

            return Arrays.stream(professionals)
                    .anyMatch(professional -> professional.id().equals(professionalId));
        } catch (RestClientException exception) {
            throw new AppointmentException(AppointmentErrorCode.PROFESSIONAL_LOOKUP_UNAVAILABLE);
        }

    }
}
