package com.hyedam.instagram.member.dto;

import com.hyedam.instagram.member.entity.Gender;
import io.swagger.v3.oas.annotations.media.Schema;

public record MemberSignupRequestDto(
        @Schema(description = "로그인 아이디", example = "hyedam123")
        String loginId,

        @Schema(description = "비밀번호", example = "test1234!")
        String password,

        @Schema(description = "이름", example = "한혜담")
        String name,

        @Schema(description = "사용자 이름(닉네임)", example = "h.h_dam")
        String username,

        @Schema(description = "성별", example = "FEMALE")
        Gender gender,

        @Schema(description = "소개", example = "안녕하세요")
        String bio,

        @Schema(description = "링크", example = "https://example.com")
        String link) {
}