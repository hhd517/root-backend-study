package com.hyedam.instagram.member.service;

import com.hyedam.instagram.member.dto.MemberSignupRequestDto;
import com.hyedam.instagram.member.dto.MemberUpdateRequestDto;
import com.hyedam.instagram.member.entity.Member;

import java.util.UUID;

public interface MemberService {
    Member signup(MemberSignupRequestDto requestDto);
    Member getProfile(UUID uuid);
    Member updateProfile(UUID uuid, MemberUpdateRequestDto requestDto);
    void withdraw(UUID uuid);
}
