package com.linkor.server.domain.auth.controller;

import com.linkor.server.domain.auth.dto.KakaoLoginRequest;
import com.linkor.server.domain.auth.dto.LoginResponse;
import com.linkor.server.domain.auth.service.AuthService;
import com.linkor.server.domain.auth.success.AuthSuccessCode;
import com.linkor.server.domain.user.entity.User;
import com.linkor.server.domain.user.repository.UserRepository;
import com.linkor.server.global.jwt.JwtProvider;
import com.linkor.server.global.response.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@Tag(
    name = "Auth",
    description = "인증 관련 API"
)
@RestController
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final UserRepository userRepository;
    private final JwtProvider jwtProvider;

    @Operation(
        summary = "카카오 로그인",
        description = "카카오 SDK access token으로 로그인 및 자동 회원가입 후, 서비스 JWT를 발급합니다."
    )
    @PostMapping("/auth/login/kakao")
    public ResponseEntity<ApiResponse<LoginResponse>> kakaoLogin(
        @Valid @RequestBody KakaoLoginRequest loginRequest) {
        String token = authService.kakaoLogin(loginRequest.kakaoAccessToken());
        return ApiResponse.success(
            AuthSuccessCode.KAKAO_LOGIN_SUCCESS,
            new LoginResponse(token)
        );
    }

    @Operation(summary = "[개발용] 테스트 토큰 발급", description = "테스트용 유저를 자동 생성하고 JWT를 반환합니다. 개발 환경 전용입니다.")
    @GetMapping("/auth/test-token")
    public ResponseEntity<ApiResponse<LoginResponse>> testToken() {
        User user = userRepository.findBySocialId("test-user-001")
            .orElseGet(() -> userRepository.save(
                User.createKakaoUser("test-user-001", "test@linkor.com", "테스터", null)
            ));
        String token = jwtProvider.createToken(user.getSocialId());
        return ApiResponse.success(AuthSuccessCode.KAKAO_LOGIN_SUCCESS, new LoginResponse(token));
    }

}
