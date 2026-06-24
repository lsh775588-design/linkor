package com.linkor.server.domain.onboarding.success;

import com.linkor.server.global.success.BaseSuccessCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum OnboardingSuccessCode implements BaseSuccessCode {
    ONBOARDING_SUCCESS(HttpStatus.CREATED, "ONBOARDING201", "온보딩이 완료되었습니다.");

    private final HttpStatus httpStatus;
    private final String code;
    private final String message;
}
