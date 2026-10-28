package com.hyedam.instagram.memo.service;

import com.hyedam.instagram.memo.dto.MemoListResponseDto;
import com.hyedam.instagram.memo.entity.Memo;

import java.util.List;
import java.util.UUID;

public interface MemoService {
    Memo create(UUID memberId, String content);
    Memo getMemo(UUID memberId);
    List<Memo> getMemoList();
    List<MemoListResponseDto> getMemoListV1(UUID requesterId);
    List<MemoListResponseDto> getMemoListV2(UUID requesterId);
    void delete(UUID memoId, UUID memberId);
}