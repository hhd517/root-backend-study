package com.hyedam.instagram.member.service;

import com.hyedam.instagram.global.exception.CustomException;
import com.hyedam.instagram.global.exception.ErrorCode;
import com.hyedam.instagram.member.dto.MemberSignupRequestDto;
import com.hyedam.instagram.member.dto.MemberUpdateRequestDto;
import com.hyedam.instagram.member.entity.Member;
import com.hyedam.instagram.member.repository.MemberRepository;
import com.hyedam.instagram.member.util.PasswordEncoder;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MemberServiceImpl implements MemberService {

    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public Member signup(MemberSignupRequestDto requestDto) {
        memberRepository.findByLoginId(requestDto.loginId())
                .ifPresent(m -> {
                    throw new CustomException(ErrorCode.DUPLICATE_LOGIN_ID);
                });

        if (memberRepository.existsByUsername(requestDto.username())) {
            throw new CustomException(ErrorCode.DUPLICATE_USERNAME);
        }

        String encodedPassword = passwordEncoder.encode(requestDto.password());
        Member member = Member.create(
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
    public Member getProfile(UUID id) {
        return getActiveMember(id);
    }

    @Override
    public Member updateProfile(UUID id, MemberUpdateRequestDto requestDto) {
        Member member = getActiveMember(id);

        if (!member.getUsername().equals(requestDto.username())
                && memberRepository.existsByUsername(requestDto.username())) {
            throw new CustomException(ErrorCode.DUPLICATE_USERNAME);
        }

        member.updateProfile(
                requestDto.name(),
                requestDto.username(),
                requestDto.gender(),
                requestDto.bio(),
                requestDto.link());
        return memberRepository.save(member);
    }

    @Override
    public void withdraw(UUID id) {
        Member member = getActiveMember(id);
        member.withdraw();
        memberRepository.save(member);
    }

    private Member getActiveMember(UUID id) {
        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new CustomException(ErrorCode.MEMBER_NOT_FOUND));
        if (member.isDeleted()) {
            throw new CustomException(ErrorCode.MEMBER_ALREADY_WITHDRAWN);
        }
        return member;
    }
}