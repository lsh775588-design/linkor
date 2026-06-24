package com.linkor.server.global.jwt;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.linkor.server.domain.auth.exception.AuthErrorCode;
import com.linkor.server.global.exception.BaseErrorCode;
import com.linkor.server.global.response.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {

    private final ObjectMapper objectMapper; // 객체를 JSON으로 변환

    @Override
    public void commence(
        HttpServletRequest request,
        HttpServletResponse response,
        AuthenticationException authException
    ) throws IOException {
        BaseErrorCode errorCode = AuthErrorCode.UNAUTHORIZED;

        response.setStatus(errorCode.getHttpStatus()
            .value());
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        ApiResponse<Void> body = ApiResponse.fail(errorCode);
        response.getWriter()
            .write(objectMapper.writeValueAsString(body));
    }

}
