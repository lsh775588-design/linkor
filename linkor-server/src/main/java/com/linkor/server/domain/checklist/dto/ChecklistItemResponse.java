package com.linkor.server.domain.checklist.dto;

import com.linkor.server.domain.checklist.entity.ChecklistItem;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "체크리스트 항목 응답 DTO")
public record ChecklistItemResponse(

    @Schema(description = "체크리스트 항목 ID", example = "1")
    Long id,

    @Schema(description = "항목 이름", example = "여권 유효기간 확인")
    String itemName,

    @Schema(description = "완료 여부", example = "false")
    boolean checked,

    @Schema(description = "정렬 순서", example = "1")
    int sortOrder
) {

    public static ChecklistItemResponse from(ChecklistItem item) {
        return new ChecklistItemResponse(
            item.getId(),
            item.getItemName(),
            item.isChecked(),
            item.getSortOrder()
        );
    }
}
