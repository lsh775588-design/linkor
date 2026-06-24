package com.linkor.server.domain.onboarding.entity;

import com.linkor.server.domain.onboarding.enums.Companion;
import com.linkor.server.domain.onboarding.enums.TravelType;
import com.linkor.server.domain.user.entity.User;
import com.linkor.server.global.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "travel_plans")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class TravelPlan extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(nullable = false)
    private String country;

    @Column(nullable = false)
    private LocalDate departureDate;

    @Column(nullable = false)
    private LocalDate returnDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TravelType travelType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Companion companion;

    public static TravelPlan create(
        User user,
        String country,
        LocalDate departureDate,
        LocalDate returnDate,
        TravelType travelType,
        Companion companion
    ) {
        TravelPlan plan = new TravelPlan();
        plan.user = user;
        plan.country = country;
        plan.departureDate = departureDate;
        plan.returnDate = returnDate;
        plan.travelType = travelType;
        plan.companion = companion;
        return plan;
    }
}
