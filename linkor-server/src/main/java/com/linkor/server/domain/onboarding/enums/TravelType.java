package com.linkor.server.domain.onboarding.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum TravelType {
    TOURISM("관광"),
    BUSINESS("출장"),
    STUDY("유학"),
    WORKING_HOLIDAY("워홀");

    private final String label;
}
