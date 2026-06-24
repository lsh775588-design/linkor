package com.linkor.server.domain.auth.exception;

import com.linkor.server.global.exception.BaseErrorCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum AuthErrorCode implements BaseErrorCode {
    UNAUTHORIZED(HttpStatus.UNAUTHORIZED, "AUTH401", "인증이 필요합니다."),
    KAKAO_AUTH_FAILED(HttpStatus.UNAUTHORIZED, "AUTH4011", "카카오 인증에 실패했습니다");

    private final HttpStatus httpStatus;
    private final String code;
    private final String message;
}
