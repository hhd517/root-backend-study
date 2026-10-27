package com.hyedam.instagram.global.session;

import com.hyedam.instagram.global.exception.CustomException;
import com.hyedam.instagram.global.exception.ErrorCode;

import java.util.Optional;
import java.util.UUID;

/**
 * 요청 스레드에 바인딩된 세션 정보.
 * SessionFilter가 요청 시작 시 세팅하고, 요청 종료 시 반드시 clear 한다.
 */
public final class SessionContext {

    private static final ThreadLocal<String> SESSION_KEY = new ThreadLocal<>();
    private static final ThreadLocal<UUID> MEMBER_ID = new ThreadLocal<>();

    private SessionContext() {
    }

    public static void set(String sessionKey, UUID memberId) {
        SESSION_KEY.set(sessionKey);
        MEMBER_ID.set(memberId);
    }

    public static void clear() {
        SESSION_KEY.remove();
        MEMBER_ID.remove();
    }

    public static Optional<String> getSessionKey() {
        return Optional.ofNullable(SESSION_KEY.get());
    }

    public static Optional<UUID> getMemberId() {
        return Optional.ofNullable(MEMBER_ID.get());
    }

    /** 로그인된 회원 ID를 반환하고, 없으면 401 */
    public static UUID requireMemberId() {
        return getMemberId().orElseThrow(() -> new CustomException(ErrorCode.UNAUTHORIZED));
    }
}