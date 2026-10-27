package com.hyedam.instagram.auth.dto;

import io.swagger.v3.oas.annotations.media.Schema;

public record LoginResponseDto(
        @Schema(description = "세션 키. 이후 요청 헤더(Session-Key)에 담아 보낸다.")
        String sessionKey) {
}