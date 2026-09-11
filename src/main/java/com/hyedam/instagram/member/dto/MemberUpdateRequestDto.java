package com.hyedam.instagram.member.dto;

import com.hyedam.instagram.member.entity.Gender;

public record MemberUpdateRequestDto(
        String name,
        String username,
        Gender gender,
        String bio,
        String link) {
}
