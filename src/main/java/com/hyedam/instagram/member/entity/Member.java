package com.hyedam.instagram.member.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "member")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Member {

    @Id
    @Column(name = "id")
    private UUID id;

    @Column(name = "login_id")
    private String loginId;

    @Column(name = "password")
    private String password;

    @Column(name = "name")
    private String name;

    @Column(name = "username")
    private String username;

    @Enumerated(EnumType.STRING)
    @Column(name = "gender")
    private Gender gender;

    @Column(name = "bio")
    private String bio;

    @Column(name = "link")
    private String link;

    @Column(name = "is_deleted")
    private boolean isDeleted;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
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