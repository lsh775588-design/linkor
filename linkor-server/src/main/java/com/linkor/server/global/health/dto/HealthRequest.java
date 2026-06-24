package com.linkor.server.global.health.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "헬스 체크 요청 DTO")
public record HealthRequest(

    @Schema(
        description = "테스트 이름",
        example = "linkor"
    )
    @NotBlank(message = "이름은 필수입니다.")
    String name
) {

}
