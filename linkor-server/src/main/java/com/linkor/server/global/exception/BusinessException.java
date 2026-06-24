package com.linkor.server.global.exception;

import lombok.Getter;

/**
 * 비즈니스 로직 처리 중 발생하는 사용자 정의 예외
 * <p>
 * ErrorCode를 함께 전달해서 GlobalExceptionHandler가 적절한 응답을 생성할 수 있도록 한다.
 */
@Getter
public class BusinessException extends RuntimeException {

    private final BaseErrorCode errorCode;

    public BusinessException(final BaseErrorCode errorCode) {
        super(errorCode.getMessage());
        this.errorCode = errorCode;
    }
}
