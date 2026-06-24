package com.linkor.server.global.success;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum CommonSuccessCode implements BaseSuccessCode {

    TEST_OK(HttpStatus.OK, "TEST200", "요청이 성공했습니다");

    private final HttpStatus httpStatus;
    private final String code;
    private final String message;
}
