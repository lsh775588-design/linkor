package com.linkor.server.domain.onboarding.service;

import com.linkor.server.domain.checklist.dto.ChecklistItemResponse;
import com.linkor.server.domain.checklist.entity.ChecklistItem;
import com.linkor.server.domain.checklist.enums.ChecklistTemplate;
import com.linkor.server.domain.checklist.repository.ChecklistItemRepository;
import com.linkor.server.domain.onboarding.dto.OnboardingRequest;
import com.linkor.server.domain.onboarding.dto.OnboardingResponse;
import com.linkor.server.domain.onboarding.entity.TravelPlan;
import com.linkor.server.domain.onboarding.exception.OnboardingErrorCode;
import com.linkor.server.domain.onboarding.repository.TravelPlanRepository;
import com.linkor.server.domain.user.entity.User;
import com.linkor.server.domain.user.repository.UserRepository;
import com.linkor.server.global.exception.BusinessException;
import java.util.Arrays;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class OnboardingService {

    private final UserRepository userRepository;
    private final TravelPlanRepository travelPlanRepository;
    private final ChecklistItemRepository checklistItemRepository;

    @Transactional
    public OnboardingResponse completeOnboarding(String socialId, OnboardingRequest request) {
        User user = userRepository.findBySocialId(socialId)
            .orElseThrow(() -> new BusinessException(OnboardingErrorCode.USER_NOT_FOUND));

        if (travelPlanRepository.existsByUser(user)) {
            throw new BusinessException(OnboardingErrorCode.ALREADY_ONBOARDED);
        }

        TravelPlan travelPlan = TravelPlan.create(
            user,
            request.country(),
            request.departureDate(),
            request.returnDate(),
            request.travelType(),
            request.companion()
        );
        travelPlanRepository.save(travelPlan);

        List<ChecklistItem> items = Arrays.stream(ChecklistTemplate.values())
            .map(template -> ChecklistItem.create(user, template.getItemName(), template.getSortOrder()))
            .toList();
        checklistItemRepository.saveAll(items);

        List<ChecklistItemResponse> checklistResponses = items.stream()
            .map(ChecklistItemResponse::from)
            .toList();

        return new OnboardingResponse(travelPlan.getId(), checklistResponses);
    }
}
