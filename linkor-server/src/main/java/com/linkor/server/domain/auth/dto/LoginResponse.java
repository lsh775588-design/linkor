package com.linkor.server.domain.auth.dto;

import io.swagger.v3.oas.annotations.media.Schema;

public record LoginResponse(
    @Schema(
        description = "서비스 전용 JWT",
        example = "eyJhbGci..."
    )
    String accessToken
) {

}
