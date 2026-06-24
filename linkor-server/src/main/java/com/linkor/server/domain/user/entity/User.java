package com.linkor.server.domain.user.entity;

import com.linkor.server.domain.user.enums.Role;
import com.linkor.server.domain.user.enums.SocialType;
import com.linkor.server.global.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class User extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String socialId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SocialType socialType;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private String nickname;

    @Column(nullable = true)
    private String profileImageUrl;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    // 카카오 로그인 유저 생성
    public static User createKakaoUser(
        String socialId,
        String email,
        String nickname,
        String profileImageUrl
    ) {
        User user = new User();
        user.socialId = socialId;
        user.socialType = SocialType.KAKAO;
        user.email = email;
        user.nickname = nickname;
        user.profileImageUrl = profileImageUrl;
        user.role = Role.USER;
        return user;
    }
}
