package com.hyedam.instagram.member.controller;

import com.hyedam.instagram.global.common.ApiResponse;
import com.hyedam.instagram.global.common.ResponseUtil;
import com.hyedam.instagram.global.config.SwaggerConfig;
import com.hyedam.instagram.global.session.SessionContext;
import com.hyedam.instagram.member.dto.MemberResponseDto;
import com.hyedam.instagram.member.dto.MemberSignupRequestDto;
import com.hyedam.instagram.member.dto.MemberUpdateRequestDto;
import com.hyedam.instagram.member.entity.Member;
import com.hyedam.instagram.member.service.MemberService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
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

    @Operation(summary = "프로필 조회", description = "로그인한 상태에서, 경로의 memberId에 해당하는 회원 프로필을 조회한다.")
    @SecurityRequirement(name = SwaggerConfig.SESSION_KEY)
    @GetMapping("/{memberId}")
    public ResponseEntity<ApiResponse<MemberResponseDto>> getProfile(@PathVariable UUID memberId) {
        SessionContext.requireMemberId(); // 로그인 여부만 확인
        Member member = memberService.getProfile(memberId);
        return ResponseUtil.ok(MemberResponseDto.from(member));
    }

    @Operation(summary = "프로필 수정", description = "로그인한 본인의 프로필을 수정한다.")
    @SecurityRequirement(name = SwaggerConfig.SESSION_KEY)
    @PatchMapping
    public ResponseEntity<ApiResponse<MemberResponseDto>> updateProfile(@Valid @RequestBody MemberUpdateRequestDto requestDto) {
        UUID memberId = SessionContext.requireMemberId();
        Member member = memberService.updateProfile(memberId, requestDto);
        return ResponseUtil.ok(MemberResponseDto.from(member));
    }

    @Operation(summary = "회원 탈퇴", description = "로그인한 본인 계정을 탈퇴 처리한다.")
    @SecurityRequirement(name = SwaggerConfig.SESSION_KEY)
    @DeleteMapping
    public ResponseEntity<ApiResponse<Void>> withdraw() {
        UUID memberId = SessionContext.requireMemberId();
        memberService.withdraw(memberId);
        return ResponseUtil.ok(null);
    }

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }
}