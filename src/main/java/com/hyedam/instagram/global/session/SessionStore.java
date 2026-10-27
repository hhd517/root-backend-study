package com.hyedam.instagram.global.session;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 인메모리 세션 저장소. 세션키(UUID) -> 로그인 회원 ID.
 * 접근 시마다 만료시간이 연장된다(sliding expiration).
 */
@Component
public class SessionStore {

    private final Map<String, Entry> sessions = new ConcurrentHashMap<>();
    private final Duration ttl;

    public SessionStore(@Value("${session.ttl-minutes:30}") long ttlMinutes) {
        this.ttl = Duration.ofMinutes(ttlMinutes);
    }

    public String create(UUID memberId) {
        String sessionKey = UUID.randomUUID().toString();
        sessions.put(sessionKey, new Entry(memberId, Instant.now().plus(ttl)));
        return sessionKey;
    }

    public Optional<UUID> find(String sessionKey) {
        Entry entry = sessions.computeIfPresent(sessionKey, (key, e) ->
                e.isExpired() ? null : new Entry(e.memberId(), Instant.now().plus(ttl)));
        return Optional.ofNullable(entry).map(Entry::memberId);
    }

    public void remove(String sessionKey) {
        sessions.remove(sessionKey);
    }

    private record Entry(UUID memberId, Instant expiresAt) {
        boolean isExpired() {
            return Instant.now().isAfter(expiresAt);
        }
    }
}