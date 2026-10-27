package com.hyedam.instagram.member.controller;

import com.hyedam.instagram.global.common.ApiResponse;
import com.hyedam.instagram.global.common.ResponseUtil;
import com.hyedam.instagram.member.dto.MemberResponseDto;
import com.hyedam.instagram.member.dto.MemberSignupRequestDto;
import com.hyedam.instagram.member.dto.MemberUpdateRequestDto;
import com.hyedam.instagram.member.entity.Member;
import com.hyedam.instagram.member.service.MemberService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.UUID;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Member", description = "회원 API")
@RestController
@RequestMapping("/api/v1/members")
public class MemberController {

    private final MemberService memberService;

    @Operation(summary = "회원가입")
    @PostMapping
    public ResponseEntity<ApiResponse<MemberResponseDto>> signup(@Valid @RequestBody MemberSignupRequestDto requestDto) {
        Member member = memberService.signup(requestDto);
        return ResponseUtil.created(MemberResponseDto.from(member));
    }

    @Operation(summary = "프로필 조회")
    @GetMapping("/{memberId}")
    public ResponseEntity<ApiResponse<MemberResponseDto>> getProfile(@PathVariable UUID memberId) {
        Member member = memberService.getProfile(memberId);
        return ResponseUtil.ok(MemberResponseDto.from(member));
    }

    @Operation(summary = "프로필 수정")
    @PatchMapping("/{memberId}")
    public ResponseEntity<ApiResponse<MemberResponseDto>> updateProfile(@PathVariable UUID memberId, @Valid @RequestBody MemberUpdateRequestDto requestDto) {
        Member member = memberService.updateProfile(memberId, requestDto);
        return ResponseUtil.ok(MemberResponseDto.from(member));
    }

    @Operation(summary = "회원 탈퇴")
    @DeleteMapping("/{memberId}")
    public ResponseEntity<ApiResponse<Void>> withdraw(@PathVariable UUID memberId) {
        memberService.withdraw(memberId);
        return ResponseUtil.ok(null);
    }

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }
}