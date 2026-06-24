package com.linkor.server.domain.auth.service;

import com.linkor.server.domain.auth.client.KakaoClient;
import com.linkor.server.domain.auth.dto.KakaoUserResponse;
import com.linkor.server.domain.user.entity.User;
import com.linkor.server.domain.user.repository.UserRepository;
import com.linkor.server.global.jwt.JwtProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final KakaoClient kakaoClient;
    private final UserRepository userRepository;
    private final JwtProvider jwtProvider;

    public String kakaoLogin(String accessToken) {
        // 카카오에서 사용자 정보 받기
        KakaoUserResponse userInfo = kakaoClient.getUserInfo(accessToken);

        // socialId 꺼내기 (카카오 id는 Long이니까 문자열로)
        String socialId = String.valueOf(userInfo.id());

        // db 조회해서 있으면 그대로, 없으면 가입 후 저장하기
        User user = userRepository.findBySocialId(socialId)
            .orElseGet(() -> registerNewUser(socialId, userInfo));

        // 우리 서비스 전용 JWT 발급해서 바노한
        return jwtProvider.createToken(user.getSocialId());
    }

    // 신규 회원 저장
    private User registerNewUser(String socialId, KakaoUserResponse userInfo) {
        User newUser = User.createKakaoUser(
            socialId,
            userInfo.kakaoAccount()
                .email(),
            userInfo.kakaoAccount()
                .profile()
                .nickname(),
            userInfo.kakaoAccount()
                .profile()
                .profileImageUrl()
        );

        return userRepository.save(newUser);
    }

}
