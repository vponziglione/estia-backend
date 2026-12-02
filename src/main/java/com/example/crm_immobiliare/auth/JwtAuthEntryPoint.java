package com.example.crm_immobiliare.auth;

import tools.jackson.databind.ObjectMapper;
import com.example.crm_immobiliare.shared.ErroreResponse;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class JwtAuthEntryPoint implements AuthenticationEntryPoint {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response,
                         AuthenticationException authException) throws IOException, ServletException {

        response.setStatus(HttpStatus.UNAUTHORIZED.value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);

        ErroreResponse errore = new ErroreResponse(
                HttpStatus.UNAUTHORIZED.value(),
                "Sessione scaduta o non valida. Effettua di nuovo il login."
        );

        response.getWriter().write(objectMapper.writeValueAsString(errore));
    }
}