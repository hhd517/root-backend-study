package com.hyedam.instagram.memo.service;

import com.hyedam.instagram.memo.entity.Memo;

import java.util.UUID;

public interface MemoService {
    Memo create(UUID memberId, String content);
    Memo getMemo(UUID memberId);
    void delete(UUID memoId, UUID memberId);
}
