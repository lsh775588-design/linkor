package com.linkor.server.domain.checklist.service;

import com.linkor.server.domain.checklist.dto.ChecklistItemResponse;
import com.linkor.server.domain.checklist.entity.ChecklistItem;
import com.linkor.server.domain.checklist.repository.ChecklistItemRepository;
import com.linkor.server.domain.checklist.exception.ChecklistErrorCode;
import com.linkor.server.domain.onboarding.exception.OnboardingErrorCode;
import com.linkor.server.domain.user.entity.User;
import com.linkor.server.domain.user.repository.UserRepository;
import com.linkor.server.global.exception.BusinessException;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ChecklistService {

    private final UserRepository userRepository;
    private final ChecklistItemRepository checklistItemRepository;

    @Transactional(readOnly = true)
    public List<ChecklistItemResponse> getChecklist(String socialId) {
        User user = userRepository.findBySocialId(socialId)
            .orElseThrow(() -> new BusinessException(OnboardingErrorCode.USER_NOT_FOUND));

        return checklistItemRepository.findByUserOrderBySortOrderAsc(user).stream()
            .map(ChecklistItemResponse::from)
            .toList();
    }

    @Transactional
    public ChecklistItemResponse toggleItem(String socialId, Long itemId) {
        User user = userRepository.findBySocialId(socialId)
            .orElseThrow(() -> new BusinessException(OnboardingErrorCode.USER_NOT_FOUND));

        ChecklistItem item = checklistItemRepository.findByIdAndUser(itemId, user)
            .orElseThrow(() -> new BusinessException(ChecklistErrorCode.ITEM_NOT_FOUND));

        item.toggleChecked();
        return ChecklistItemResponse.from(item);
    }
}
