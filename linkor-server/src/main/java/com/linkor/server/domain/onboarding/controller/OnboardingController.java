package com.linkor.server.domain.onboarding.controller;

import com.linkor.server.domain.onboarding.dto.OnboardingRequest;
import com.linkor.server.domain.onboarding.dto.OnboardingResponse;
import com.linkor.server.domain.onboarding.service.OnboardingService;
import com.linkor.server.domain.onboarding.success.OnboardingSuccessCode;
import com.linkor.server.global.response.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Onboarding", description = "온보딩 관련 API")
@RestController
@RequestMapping("/onboarding")
@RequiredArgsConstructor
public class OnboardingController {

    private final OnboardingService onboardingService;

    @Operation(
        summary = "온보딩 완료",
        description = "나라, 출귀국 일정, 여행 유형, 동행 여부를 입력하면 체크리스트를 자동 생성합니다."
    )
    @PostMapping
    public ResponseEntity<ApiResponse<OnboardingResponse>> completeOnboarding(
        @AuthenticationPrincipal String socialId,
        @Valid @RequestBody OnboardingRequest request
    ) {
        OnboardingResponse response = onboardingService.completeOnboarding(socialId, request);
        return ApiResponse.success(OnboardingSuccessCode.ONBOARDING_SUCCESS, response);
    }
}
