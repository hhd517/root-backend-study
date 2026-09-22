package com.hyedam.instagram.member.repository;

import com.hyedam.instagram.member.entity.Member;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Repository;

@Repository
public class MemberRepositoryImpl implements MemberRepository {

    private final Map<UUID, Member> members = new HashMap<>();

    @Override
    public Member save(Member member) {
        members.put(member.getId(), member);
        return member;
    }

    @Override
    public Optional<Member> findById(UUID id) {
        return Optional.ofNullable(members.get(id));
    }

    @Override
    public Optional<Member> findByLoginId(String loginId) {
        return members.values().stream()
                .filter(member -> member.getLoginId().equals(loginId))
                .findFirst();
    }
}