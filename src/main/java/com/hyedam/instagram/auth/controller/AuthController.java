package com.hyedam.instagram.auth.controller;

import com.hyedam.instagram.auth.dto.LoginRequestDto;
import com.hyedam.instagram.auth.dto.LoginResponseDto;
import com.hyedam.instagram.auth.service.AuthService;
import com.hyedam.instagram.global.common.ApiResponse;
import com.hyedam.instagram.global.common.ResponseUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Auth", description = "로그인/로그아웃")
@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @Operation(summary = "로그인", description = "세션을 생성하고 세션키를 반환한다. 이후 요청 시 Session-Key 헤더에 담아 보낸다.")
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponseDto>> login(@Valid @RequestBody LoginRequestDto requestDto) {
        String sessionKey = authService.login(requestDto);
        return ResponseUtil.ok(new LoginResponseDto(sessionKey));
    }

    @Operation(summary = "로그아웃", description = "헤더의 세션키에 해당하는 세션을 삭제한다.")
    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<Void>> logout() {
        authService.logout();
        return ResponseUtil.ok(null);
    }
}