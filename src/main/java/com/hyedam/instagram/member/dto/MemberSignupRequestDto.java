package com.hyedam.instagram.member.dto;

import com.hyedam.instagram.member.entity.Gender;

public record MemberSignupRequestDto(
        String loginId,
        String password,
        String name,
        String username,
        Gender gender,
        String bio,
        String link) {
}
