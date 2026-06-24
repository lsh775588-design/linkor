package com.linkor.server.domain.onboarding.dto;

import com.linkor.server.domain.onboarding.enums.Companion;
import com.linkor.server.domain.onboarding.enums.TravelType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

@Schema(description = "온보딩 요청 DTO")
public record OnboardingRequest(

    @Schema(description = "여행 나라", example = "일본")
    @NotBlank(message = "여행 나라는 필수입니다.")
    String country,

    @Schema(description = "출국 날짜", example = "2025-08-01")
    @NotNull(message = "출국 날짜는 필수입니다.")
    LocalDate departureDate,

    @Schema(description = "귀국 날짜", example = "2025-08-10")
    @NotNull(message = "귀국 날짜는 필수입니다.")
    LocalDate returnDate,

    @Schema(description = "여행 유형 (TOURISM/BUSINESS/STUDY/WORKING_HOLIDAY)", example = "TOURISM")
    @NotNull(message = "여행 유형은 필수입니다.")
    TravelType travelType,

    @Schema(description = "동행 여부 (ALONE/WITH_OTHERS)", example = "ALONE")
    @NotNull(message = "동행 여부는 필수입니다.")
    Companion companion
) {

}
