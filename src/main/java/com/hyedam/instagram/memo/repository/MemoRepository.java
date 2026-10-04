package com.hyedam.instagram.memo.repository;

import com.hyedam.instagram.memo.entity.Memo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface MemoRepository extends JpaRepository<Memo, UUID> {
    Optional<Memo> findByMemberId(UUID memberId);
}
