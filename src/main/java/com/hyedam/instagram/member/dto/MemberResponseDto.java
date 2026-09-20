package com.hyedam.instagram.member.dto;

import com.hyedam.instagram.member.entity.Gender;
import com.hyedam.instagram.member.entity.Member;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.UUID;

public record MemberResponseDto(
        @Schema(description = "회원 고유 식별자")
        UUID uuid,

        @Schema(description = "로그인 아이디")
        String loginId,

        @Schema(description = "이름")
        String name,

        @Schema(description = "사용자 이름(닉네임)")
        String username,

        @Schema(description = "성별")
        Gender gender,

        @Schema(description = "소개")
        String bio,

        @Schema(description = "링크")
        String link) {

    public static MemberResponseDto from(Member member) {
        return new MemberResponseDto(
                member.getUuid(),
                member.getLoginId(),
                member.getName(),
                member.getUsername(),
                member.getGender(),
                member.getBio(),
                member.getLink());
    }
}