package com.hyedam.instagram.memo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "memo")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Memo {

    @Id
    @Column(name = "id")
    private UUID id;

    @Column(name = "member_id")
    private UUID memberId;

    @Column(name = "content")
    private String content;

    @Column(name = "is_deleted")
    private boolean isDeleted;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    private Memo(UUID memberId, String content) {
        this.id = UUID.randomUUID();
        this.memberId = memberId;
        this.content = content;
        this.isDeleted = false;
        this.createdAt = LocalDateTime.now();
    }

    public static Memo create(UUID memberId, String content) {
        return new Memo(memberId, content);
    }

    public void delete() {
        this.isDeleted = true;
    }
}
