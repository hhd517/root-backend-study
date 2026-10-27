package com.hyedam.instagram.global.exception;

import org.springframework.http.HttpStatus;

public enum ErrorCode {

    // 400 - 비즈니스 에러 / 잘못된 요청
    INVALID_INPUT(HttpStatus.BAD_REQUEST, "잘못된 요청입니다."),
    DUPLICATE_USERNAME(HttpStatus.BAD_REQUEST, "이미 존재하는 사용자 이름입니다."),
    DUPLICATE_LOGIN_ID(HttpStatus.BAD_REQUEST, "이미 존재하는 아이디입니다."),

    // 401 - 인증 실패
    UNAUTHORIZED(HttpStatus.UNAUTHORIZED, "로그인이 필요합니다."),
    LOGIN_FAILED(HttpStatus.UNAUTHORIZED, "아이디 또는 비밀번호가 일치하지 않습니다."),

    // 404 - 리소스 없음
    MEMBER_NOT_FOUND(HttpStatus.NOT_FOUND, "회원이 존재하지 않습니다."),
    MEMO_NOT_FOUND(HttpStatus.NOT_FOUND, "메모가 존재하지 않습니다."),
    MEMO_ACCESS_DENIED(HttpStatus.BAD_REQUEST, "본인이 작성한 메모만 삭제할 수 있습니다."),
    MEMBER_ALREADY_WITHDRAWN(HttpStatus.NOT_FOUND, "이미 탈퇴한 회원입니다."),

    // 500 - 알 수 없는 에러
    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "서버 내부 오류가 발생했습니다.");

    private final HttpStatus status;
    private final String message;

    ErrorCode(HttpStatus status, String message) {
        this.status = status;
        this.message = message;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }
}