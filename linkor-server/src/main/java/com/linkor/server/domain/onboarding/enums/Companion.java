package com.linkor.server.domain.onboarding.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Companion {
    ALONE("혼자"),
    WITH_OTHERS("동행");

    private final String label;
}
