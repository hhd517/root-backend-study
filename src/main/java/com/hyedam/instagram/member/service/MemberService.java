package com.hyedam.instagram.member.service;

import com.hyedam.instagram.member.dto.MemberSignupRequestDto;
import com.hyedam.instagram.member.entity.Member;

public interface MemberService {
    Member signup(MemberSignupRequestDto requestDto);
}
