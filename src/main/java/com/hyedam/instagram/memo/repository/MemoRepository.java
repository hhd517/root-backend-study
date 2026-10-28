package com.hyedam.instagram.memo.repository;

import com.hyedam.instagram.memo.dto.MemoListResponseDto;
import com.hyedam.instagram.memo.entity.Memo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface MemoRepository extends JpaRepository<Memo, UUID> {
    Optional<Memo> findByIdAndMemberId(UUID id, UUID memberId);
    Optional<Memo> findByMemberIdAndExpireAtAfterAndIsDeletedFalse(UUID memberId, LocalDateTime time);
    List<Memo> findAllByExpireAtAfterAndIsDeletedFalse(LocalDateTime time);

    @Query("""
            SELECT new com.hyedam.instagram.memo.dto.MemoListResponseDto(
                m.id, m.memberId, me.username, m.content, m.createdAt,
                m.memberId = :requesterId)
            FROM Memo m
            JOIN Member me ON m.memberId = me.id
            WHERE m.isDeleted = false AND m.expireAt > CURRENT_TIMESTAMP
            ORDER BY CASE WHEN m.memberId = :requesterId THEN 0 ELSE 1 END, m.createdAt DESC
            """)
    List<MemoListResponseDto> findMemoListWithIsMine(@Param("requesterId") UUID requesterId);
}