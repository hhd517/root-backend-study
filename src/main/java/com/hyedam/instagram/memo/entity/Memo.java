package com.hyedam.instagram.memo.entity;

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
    private UUID id;

    private UUID memberId;
    private String content;
    private LocalDateTime createdAt;

    private Memo(UUID memberId, String content) {
        this.id = UUID.randomUUID();
        this.memberId = memberId;
        this.content = content;
        this.createdAt = LocalDateTime.now();
    }

    public static Memo create(UUID memberId, String content) {
        return new Memo(memberId, content);
    }
}
