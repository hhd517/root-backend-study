package com.hyedam.instagram.member.repository;

import com.hyedam.instagram.member.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface MemberRepository extends JpaRepository<Member, UUID> {
    boolean existsByLoginId(String loginId);
    boolean existsByUsername(String username);
    Optional<Member> findByLoginId(String loginId);
}
