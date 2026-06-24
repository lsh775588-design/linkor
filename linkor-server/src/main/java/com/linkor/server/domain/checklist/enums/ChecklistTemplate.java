package com.linkor.server.domain.checklist.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ChecklistTemplate {
    PASSPORT(1, "여권 유효기간 확인"),
    VISA(2, "비자 신청/발급 확인"),
    FLIGHT(3, "항공권 예매"),
    ACCOMMODATION(4, "숙소 예약"),
    INSURANCE(5, "여행자 보험 가입"),
    EXCHANGE(6, "환전"),
    SIM(7, "로밍 또는 현지 유심 준비"),
    PACKING(8, "여행 짐 싸기"),
    HOME_CHECK(9, "출국 전 집 점검"),
    EMERGENCY_CONTACT(10, "비상 연락처 저장");

    private final int sortOrder;
    private final String itemName;
}
