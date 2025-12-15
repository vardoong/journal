package com.vardoong.journal.global.config.security;

import com.vardoong.journal.domain.auth.infra.jwt.JwtAuthException;
import com.vardoong.journal.global.response.ErrorResponse;
import com.vardoong.journal.global.response.ResponseCode;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NullMarked;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;

@RequiredArgsConstructor
@Component
public class CustomAuthenticationEntryPoint implements AuthenticationEntryPoint {

    private final ObjectMapper objectMapper;

    @Override
    @NullMarked
    public void commence(
            HttpServletRequest request,
            HttpServletResponse response,
            AuthenticationException authException
    ) throws IOException {

        ResponseCode responseCode =
                (authException instanceof JwtAuthException jwtEx)
                        ? jwtEx.getResponseCode()
                        : ResponseCode.UNAUTHORIZED;

        response.setCharacterEncoding("UTF-8");
        response.setStatus(responseCode.getHttpStatus().value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.getWriter().write(
                objectMapper.writeValueAsString(
                        ErrorResponse.of(responseCode)
                )
        );
    }
}