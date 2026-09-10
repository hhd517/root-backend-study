package com.hyedam.instagram.member.dto;

import com.hyedam.instagram.member.entity.Gender;
import com.hyedam.instagram.member.entity.Member;
import java.util.UUID;

public record MemberResponseDto(
        UUID uuid,
        String loginId,
        String name,
        String username,
        Gender gender,
        String bio,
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
