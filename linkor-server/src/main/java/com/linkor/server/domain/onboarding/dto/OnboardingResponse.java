package com.linkor.server.domain.onboarding.dto;

import com.linkor.server.domain.checklist.dto.ChecklistItemResponse;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

@Schema(description = "온보딩 완료 응답 DTO")
public record OnboardingResponse(

    @Schema(description = "생성된 여행 플랜 ID", example = "1")
    Long travelPlanId,

    @Schema(description = "자동 생성된 체크리스트 항목 목록")
    List<ChecklistItemResponse> checklistItems
) {

}
