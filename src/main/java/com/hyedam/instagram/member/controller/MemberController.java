package com.hyedam.instagram.member.controller;

import com.hyedam.instagram.member.dto.MemberResponseDto;
import com.hyedam.instagram.member.dto.MemberSignupRequestDto;
import com.hyedam.instagram.member.entity.Member;
import com.hyedam.instagram.member.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/members")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @PostMapping
    public ResponseEntity<MemberResponseDto> signup(@RequestBody MemberSignupRequestDto requestDto) {
        Member member = memberService.signup(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(MemberResponseDto.from(member));
    }
}
