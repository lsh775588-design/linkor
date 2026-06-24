package com.linkor.server.domain.checklist.controller;

import com.linkor.server.domain.checklist.dto.ChecklistItemResponse;
import com.linkor.server.domain.checklist.service.ChecklistService;
import com.linkor.server.domain.checklist.success.ChecklistSuccessCode;
import com.linkor.server.global.response.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Checklist", description = "체크리스트 관련 API")
@RestController
@RequestMapping("/checklist")
@RequiredArgsConstructor
public class ChecklistController {

    private final ChecklistService checklistService;

    @Operation(summary = "체크리스트 조회", description = "현재 유저의 체크리스트 항목을 전체 조회합니다.")
    @GetMapping
    public ResponseEntity<ApiResponse<List<ChecklistItemResponse>>> getChecklist(
        @AuthenticationPrincipal String socialId
    ) {
        List<ChecklistItemResponse> response = checklistService.getChecklist(socialId);
        return ApiResponse.success(ChecklistSuccessCode.CHECKLIST_FETCHED, response);
    }

    @Operation(summary = "체크리스트 항목 토글", description = "체크리스트 항목의 완료 여부를 전환합니다.")
    @PatchMapping("/{itemId}/toggle")
    public ResponseEntity<ApiResponse<ChecklistItemResponse>> toggleItem(
        @AuthenticationPrincipal String socialId,
        @PathVariable Long itemId
    ) {
        ChecklistItemResponse response = checklistService.toggleItem(socialId, itemId);
        return ApiResponse.success(ChecklistSuccessCode.CHECKLIST_ITEM_TOGGLED, response);
    }
}
