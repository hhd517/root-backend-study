package com.hyedam.instagram.member.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Member {

    @Id
    private UUID id;

    private String loginId;
    private String password;
    private String name;
    private String username;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    private String bio;
    private String link;
    private boolean isDeleted;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private Member(String loginId, String password, String name, String username,
                   Gender gender, String bio, String link) {
        this.id = UUID.randomUUID();
        this.loginId = loginId;
        this.password = password;
        this.name = name;
        this.username = username;
        this.gender = gender;
        this.bio = bio;
        this.link = link;
        this.isDeleted = false;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = this.createdAt;
    }

    public static Member create(String loginId, String password, String name, String username,
                                Gender gender, String bio, String link) {
        return new Member(loginId, password, name, username, gender, bio, link);
    }

    public void updateProfile(String name, String username, Gender gender,
                              String bio, String link) {
        this.name = name;
        this.username = username;
        this.gender = gender;
        this.bio = bio;
        this.link = link;
        this.updatedAt = LocalDateTime.now();
    }

    public void withdraw() {
        this.isDeleted = true;
        this.updatedAt = LocalDateTime.now();
    }
}