package com.linkor.server.global.health.controller;

import com.linkor.server.global.exception.BusinessException;
import com.linkor.server.global.exception.CommonErrorCode;
import com.linkor.server.global.health.dto.HealthRequest;
import com.linkor.server.global.response.ApiResponse;
import com.linkor.server.global.success.CommonSuccessCode;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@Tag(
    name = "Health",
    description = "서버 상태 확인용 API"
)
@RestController
public class HealthController {

    @Operation(
        summary = "헬스 체크",
        description = "서버가 정상적으로 동작하는지 확인합니다."
    )
    @GetMapping("/health")
    public ResponseEntity<ApiResponse<String>> health() {

        return ApiResponse.success(

            CommonSuccessCode.TEST_OK,
            "ok"
        );
    }

    @Operation(
        summary = "예외 테스트",
        description = "BusinessException이 정상적으로 처리되는지 확인합니다."
    )
    @GetMapping("/health/error")
    public ApiResponse<String> healthError() {
        throw new BusinessException(CommonErrorCode.TEST_ERROR);
    }

    @Operation(
        summary = "Validation 테스트",
        description = "요청값 검증이 정상적으로 동작하는지 확인합니다."
    )
    @PostMapping("/health/validation")
    public ResponseEntity<ApiResponse<String>> validationTest(
        @Valid @RequestBody HealthRequest request
    ) {
        return ApiResponse.success(
            CommonSuccessCode.TEST_OK,
            request.name()
        );
    }
}
