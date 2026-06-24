package com.linkor.server.domain.checklist.exception;

import com.linkor.server.global.exception.BaseErrorCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ChecklistErrorCode implements BaseErrorCode {
    ITEM_NOT_FOUND(HttpStatus.NOT_FOUND, "CHECKLIST404", "체크리스트 항목을 찾을 수 없습니다.");

    private final HttpStatus httpStatus;
    private final String code;
    private final String message;
}
