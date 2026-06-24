package com.linkor.server.domain.onboarding.repository;

import com.linkor.server.domain.onboarding.entity.TravelPlan;
import com.linkor.server.domain.user.entity.User;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TravelPlanRepository extends JpaRepository<TravelPlan, Long> {

    boolean existsByUser(User user);

    Optional<TravelPlan> findByUser(User user);
}
