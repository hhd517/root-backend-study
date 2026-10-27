package com.hyedam.instagram.memo.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import com.hyedam.instagram.global.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "memo")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Memo extends BaseEntity {

    @Id
    @Column(name = "id")
    private UUID id;

    @Column(name = "member_id")
    private UUID memberId;

    @Column(name = "content")
    private String content;

    @Column(name = "is_deleted")
    private boolean isDeleted;

    @Column(name = "expire_at")
    private LocalDateTime expireAt;

    private Memo(UUID memberId, String content) {
        this.id = UUID.randomUUID();
        this.memberId = memberId;
        this.content = content;
        this.isDeleted = false;
        this.expireAt = LocalDateTime.now().plusHours(24); // 만료 기준은 실제 요구사항에 맞게 조정
    }

    public static Memo create(UUID memberId, String content) {
        return new Memo(memberId, content);
    }

    public void delete() {
        this.isDeleted = true;
    }

    public boolean isExpired() {
        return LocalDateTime.now().isAfter(expireAt);
    }
}