package com.hyedam.instagram.memo.service;

import com.hyedam.instagram.global.exception.CustomException;
import com.hyedam.instagram.global.exception.ErrorCode;
import com.hyedam.instagram.memo.entity.Memo;
import com.hyedam.instagram.memo.repository.MemoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MemoServiceImpl implements MemoService {

    private final MemoRepository memoRepository;

    @Override
    public Memo create(UUID memberId, String content) {
        Memo memo = Memo.create(memberId, content);
        return memoRepository.save(memo);
    }

    @Override
    public Memo getMemo(UUID memberId) {
        Memo memo = memoRepository.findByMemberId(memberId)
                .orElseThrow(() -> new CustomException(ErrorCode.MEMO_NOT_FOUND));

        if (memo.getCreatedAt().isBefore(LocalDateTime.now().minusHours(24))) {
            memoRepository.deleteById(memo.getId());
            throw new CustomException(ErrorCode.MEMO_NOT_FOUND);
        }

        return memo;
    }

    @Override
    public void delete(UUID memoId, UUID memberId) {
        Memo memo = memoRepository.findById(memoId)
                .orElseThrow(() -> new CustomException(ErrorCode.MEMO_NOT_FOUND));

        if (!memo.getMemberId().equals(memberId)) {
            throw new CustomException(ErrorCode.MEMO_ACCESS_DENIED);
        }

        memoRepository.deleteById(memoId);
    }
}
