package com.odontogama.scheduling.appointment.infrastructure.professional;

import com.odontogama.scheduling.appointment.domain.exception.AppointmentErrorCode;
import com.odontogama.scheduling.appointment.domain.exception.AppointmentException;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestClient;

import java.io.IOException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withException;

public class AuthProfessionalLookupAdapterTest {


    @Test
    void shouldThrowWhenAuthIsDown() {
        RestClient.Builder builder = RestClient.builder().baseUrl("http://auth");

        MockRestServiceServer authServer = MockRestServiceServer.bindTo(builder).build();

        authServer.expect(requestTo("http://auth/users/professionals"))
                .andRespond(withException(new IOException("auth is down")));

        MockHttpServletRequest request = new MockHttpServletRequest();
        request.addHeader("Authorization", "Bearer token");

        AuthProfessionalLookupAdapter adapter =
                new AuthProfessionalLookupAdapter(builder.build(), request);

        AppointmentException exception = assertThrows(AppointmentException.class,
                () -> adapter.existsById(12L));

        assertThat(exception.getErrorCode())
                .isEqualTo(AppointmentErrorCode.PROFESSIONAL_LOOKUP_UNAVAILABLE);
    }
}
