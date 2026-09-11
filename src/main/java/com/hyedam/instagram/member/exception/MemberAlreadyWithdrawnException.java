package com.hyedam.instagram.member.exception;

public class MemberAlreadyWithdrawnException extends RuntimeException {

    public MemberAlreadyWithdrawnException(String message) {
        super(message);
    }
}
