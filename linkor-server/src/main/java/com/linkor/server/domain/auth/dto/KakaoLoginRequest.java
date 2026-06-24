package com.linkor.server.domain.auth.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(
    description = "카카오 로그인 요청 DTO"
)
public record KakaoLoginRequest(
    @Schema(
        description = "카카오 SDK 로그인으로 받은 access token",
        example = "kQ8..."
    )
    @NotBlank(message = "access token은 필수입니다.")
    String kakaoAccessToken
) {

}
