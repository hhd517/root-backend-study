package com.hyedam.instagram.member.repository.repository;

import com.hyedam.instagram.member.entity.Member;
import java.util.Optional;
import java.util.UUID;

public interface MemberRepository {
    Member save(Member member);
    Optional<Member> findByUuid(UUID uuid);
    Optional<Member> findByLoginId(String LoginId);
}
