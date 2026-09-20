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
        Optional<Member> existing = findById(member.getId());
        if (existing.isPresent()) {
            members.remove(existing.get());
        }
        members.add(member);
        return member;
    }

    @Override
    public Optional<Member> findById(UUID id) {
        return members.stream()
                .filter(member -> member.getId().equals(id))
                .findFirst();
    }

    @Override
    public Optional<Member> findByLoginId(String loginId) {
        return members.stream()
                .filter(member -> member.getLoginId().equals(loginId))
                .findFirst();
    }
}
