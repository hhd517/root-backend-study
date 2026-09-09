package com.hyedam.instagram.member.repository;

import com.hyedam.instagram.member.entity.Member;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Repository;

@Repository
public class MemberRepositoryImpl implements MemberRepository {

    private final List<Member> members = new ArrayList<>();

    @Override
    public Member save(Member member) {
        Optional<Member> existing = findByUuid(member.getUuid());
        if (existing.isPresent()) {
            members.remove(existing.get());
        }
        members.add(member);
        return member;
    }

    @Override
    public Optional<Member> findByUuid(UUID uuid) {
        return members.stream()
                .filter(member -> member.getUuid().equals(uuid))
                .findFirst();
    }

    @Override
    public Optional<Member> findByLoginId(String loginId) {
        return members.stream()
                .filter(member -> member.getLoginId().equals(loginId))
                .findFirst();
    }
}
