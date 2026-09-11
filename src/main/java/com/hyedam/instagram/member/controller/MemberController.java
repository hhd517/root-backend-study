package com.hyedam.instagram.member.controller;

import com.hyedam.instagram.member.dto.MemberResponseDto;
import com.hyedam.instagram.member.dto.MemberSignupRequestDto;
import com.hyedam.instagram.member.dto.MemberUpdateRequestDto;
import com.hyedam.instagram.member.entity.Member;
import com.hyedam.instagram.member.service.MemberService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Tag(name = "Member", description = "회원 API")
@RestController
@RequestMapping("/api/v1/members")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @Operation(summary = "회원가입")
    @PostMapping
    public ResponseEntity<MemberResponseDto> signup(@RequestBody MemberSignupRequestDto requestDto) {
        Member member = memberService.signup(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(MemberResponseDto.from(member));
    }

    @Operation(summary = "프로필 조회")
    @GetMapping("/{uuid}")
    public ResponseEntity<MemberResponseDto> getProfile(@PathVariable UUID uuid) {
        Member member = memberService.getProfile(uuid);
        return ResponseEntity.ok(MemberResponseDto.from(member));
    }

    @Operation(summary = "프로필 수정")
    @PatchMapping("/{uuid}")
    public ResponseEntity<MemberResponseDto> updateProfile(
            @PathVariable UUID uuid, @RequestBody MemberUpdateRequestDto requestDto) {
        Member member = memberService.updateProfile(uuid, requestDto);
        return ResponseEntity.ok(MemberResponseDto.from(member));
    }

    @Operation(summary = "회원 탈퇴")
    @DeleteMapping("/{uuid}")
    public ResponseEntity<MemberResponseDto> withdraw(@PathVariable UUID uuid) {
        memberService.withdraw(uuid);
        return ResponseEntity.noContent().build();
    }
}
