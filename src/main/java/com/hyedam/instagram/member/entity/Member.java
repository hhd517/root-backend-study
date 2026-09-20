package com.hyedam.instagram.member.entity;

import java.time.LocalDateTime;
import java.util.UUID;
import lombok.Getter;

@Getter
public class Member {
    private UUID uuid;
    private String loginId;
    private String password;
    private String name;
    private String username;
    private Gender gender;
    private String bio;
    private String link;
    private boolean deleted;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private Member(String loginId, String password, String name, String username,
                   Gender gender, String bio, String link) {
        this.uuid = UUID.randomUUID();
        this.loginId = loginId;
        this.password = password;
        this.name = name;
        this.username = username;
        this.gender = gender;
        this.bio = bio;
        this.link = link;
        this.deleted = false;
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
        this.deleted = true;
        this.updatedAt = LocalDateTime.now();
    }
}