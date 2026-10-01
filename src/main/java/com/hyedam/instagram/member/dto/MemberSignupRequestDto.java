package com.hyedam.instagram.member.dto;

import com.hyedam.instagram.member.entity.Gender;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record MemberSignupRequestDto(
        @Schema(description = "로그인 아이디", example = "hyedam123")
        @NotBlank(message = "로그인 아이디는 필수입니다.")
        String loginId,

        @Schema(description = "비밀번호", example = "test1234!")
        @NotBlank(message = "비밀번호는 필수입니다.")
        String password,

        @Schema(description = "이름", example = "한혜담")
        @NotBlank(message = "이름은 필수입니다.")
        @Size(max = 20, message = "이름은 20자를 넘을 수 없습니다.")
        String name,

        @Schema(description = "사용자 이름(닉네임)", example = "h.h_dam")
        @NotBlank(message = "사용자 이름은 필수입니다.")
        @Size(max = 10, message = "사용자 이름은 10자를 넘을 수 없습니다.")
        String username,

        @Schema(description = "성별", example = "WOMEN")
        @NotNull(message = "성별은 필수입니다.")
        Gender gender,

        @Schema(description = "소개", example = "안녕하세요")
        @Size(max = 500, message = "소개는 500자를 넘을 수 없습니다.")
        String bio,

        @Schema(description = "링크", example = "https://example.com")
        @Size(max = 2000, message = "링크는 2000자를 넘을 수 없습니다.")
        String link) {
}