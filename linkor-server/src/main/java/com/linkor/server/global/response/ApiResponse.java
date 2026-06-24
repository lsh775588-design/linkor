package com.linkor.server.global.response;

import com.linkor.server.global.exception.BaseErrorCode;
import com.linkor.server.global.success.BaseSuccessCode;
import org.springframework.http.ResponseEntity;

/**
 * 모든 API 응답을 공통 형식으로 반환하기 위한 Wrapper
 * <p>
 * 성공 및 실패 여부와 관계없이 동일한 JSON 구조를 유지해서 FE가 일관된 방식으로 응답을 처리할 수 있게 해줍니다.
 *
 * @param success
 * @param code
 * @param message
 * @param data
 * @param <T>
 */
public record ApiResponse<T>(
    boolean success,
    String code,
    String message,
    T data
) {

    public static <T> ResponseEntity<ApiResponse<T>> success(BaseSuccessCode successCode, T data) {
        ApiResponse<T> body = new ApiResponse<>(
            true,
            successCode.getCode(),
            successCode.getMessage(),
            data
        );

        return ResponseEntity.status(successCode.getHttpStatus())
            .body(body);
    }

    public static <T> ApiResponse<T> fail(
        BaseErrorCode errorCode
    ) {
        return new ApiResponse<>(
            false,
            errorCode.getCode(),
            errorCode.getMessage(),
            null
        );
    }
}
