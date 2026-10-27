package com.hyedam.instagram.auth.service;

import com.hyedam.instagram.auth.dto.LoginRequestDto;

public interface AuthService {
    String login(LoginRequestDto requestDto);
    void logout();
}