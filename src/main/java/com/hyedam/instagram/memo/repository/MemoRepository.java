package com.hyedam.instagram.memo.repository;

import com.hyedam.instagram.memo.entity.Memo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

public interface MemoRepository extends JpaRepository<Memo, UUID> {
    Optional<Memo> findByIdAndMemberId(UUID id, UUID memberId);
    Optional<Memo> findByMemberIdAndCreatedAtAfterAndIsDeletedFalse(UUID memberId, LocalDateTime time);
}
