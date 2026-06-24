package com.linkor.server.domain.checklist.success;

import com.linkor.server.global.success.BaseSuccessCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ChecklistSuccessCode implements BaseSuccessCode {
    CHECKLIST_FETCHED(HttpStatus.OK, "CHECKLIST200", "체크리스트를 조회했습니다."),
    CHECKLIST_ITEM_TOGGLED(HttpStatus.OK, "CHECKLIST2001", "체크리스트 항목 상태가 변경되었습니다.");

    private final HttpStatus httpStatus;
    private final String code;
    private final String message;
}
