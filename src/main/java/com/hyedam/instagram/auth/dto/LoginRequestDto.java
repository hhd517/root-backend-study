package com.hyedam.instagram.auth.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

public record LoginRequestDto(
        @Schema(description = "로그인 아이디", example = "hyedam123")
        @NotBlank(message = "로그인 아이디는 필수입니다.")
        String loginId,

        @Schema(description = "비밀번호", example = "test1234!")
        @NotBlank(message = "비밀번호는 필수입니다.")
        String password) {
}