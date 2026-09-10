package com.hyedam.instagram.member.service;

import com.hyedam.instagram.member.dto.MemberSignupRequestDto;
import com.hyedam.instagram.member.entity.Member;
import com.hyedam.instagram.member.exception.DuplicateLoginIdException;
import com.hyedam.instagram.member.exception.MemberNotFoundException;
import com.hyedam.instagram.member.repository.MemberRepository;
import com.hyedam.instagram.member.util.PasswordEncoder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MemberServiceImpl implements MemberService {

    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public Member signup(MemberSignupRequestDto requestDto) {
        memberRepository.findByLoginId(requestDto.loginId())
                .ifPresent(m -> {
                    throw new DuplicateLoginIdException("이미 존재하는 아이디입니다.");
                });

        String encodedPassword = passwordEncoder.encode(requestDto.password());
        Member member = new Member(
                requestDto.loginId(),
                encodedPassword,
                requestDto.name(),
                requestDto.username(),
                requestDto.gender(),
                requestDto.bio(),
                requestDto.link());
        return memberRepository.save(member);
    }

    @Override
    public Member getProfile(UUID uuid) {
        return memberRepository.findByUuid(uuid)
                .orElseThrow(() -> new MemberNotFoundException("회원이 존재하지 않습니다."));
    }
}
