package com.hyedam.instagram.auth.service;

import com.hyedam.instagram.auth.dto.LoginRequestDto;
import com.hyedam.instagram.global.exception.CustomException;
import com.hyedam.instagram.global.exception.ErrorCode;
import com.hyedam.instagram.global.session.SessionContext;
import com.hyedam.instagram.global.session.SessionStore;
import com.hyedam.instagram.member.entity.Member;
import com.hyedam.instagram.member.repository.MemberRepository;
import com.hyedam.instagram.member.util.PasswordEncoder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;
    private final SessionStore sessionStore;

    @Override
    public String login(LoginRequestDto requestDto) {
        Member member = memberRepository.findByLoginId(requestDto.loginId())
                .filter(m -> !m.isDeleted())
                .orElseThrow(() -> new CustomException(ErrorCode.LOGIN_FAILED));

        String encoded = passwordEncoder.encode(requestDto.password());
        if (!encoded.equals(member.getPassword())) {
            throw new CustomException(ErrorCode.LOGIN_FAILED);
        }

        return sessionStore.create(member.getId());
    }

    @Override
    public void logout() {
        SessionContext.getSessionKey().ifPresent(sessionStore::remove);
    }
}