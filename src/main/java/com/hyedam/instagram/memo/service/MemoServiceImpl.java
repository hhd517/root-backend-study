package com.hyedam.instagram.memo.service;

import com.hyedam.instagram.global.exception.CustomException;
import com.hyedam.instagram.global.exception.ErrorCode;
import com.hyedam.instagram.mapper.MemoMapper;
import com.hyedam.instagram.member.repository.MemberRepository;
import com.hyedam.instagram.memo.dto.MemoListResponseDto;
import com.hyedam.instagram.memo.entity.Memo;
import com.hyedam.instagram.memo.repository.MemoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MemoServiceImpl implements MemoService {

    private final MemoRepository memoRepository;
    private final MemberRepository memberRepository;
    private final MemoMapper memoMapper;

    @Override
    public Memo create(UUID memberId, String content) {
        memberRepository.findById(memberId)
                .filter(member -> !member.isDeleted())
                .orElseThrow(() -> new CustomException(ErrorCode.MEMBER_NOT_FOUND));

        Memo memo = Memo.create(memberId, content);
        return memoRepository.save(memo);
    }

    @Override
    public Memo getMemo(UUID memberId) {
        return memoRepository.findByMemberIdAndExpireAtAfterAndIsDeletedFalse(memberId, LocalDateTime.now())
                .orElseThrow(() -> new CustomException(ErrorCode.MEMO_NOT_FOUND));
    }

    @Override
    public List<Memo> getMemoList() {
        return memoRepository.findAllByExpireAtAfterAndIsDeletedFalse(LocalDateTime.now());
    }

    @Override
    public List<MemoListResponseDto> getMemoListV1(UUID requesterId) {
        return memoMapper.findMemoList(requesterId.toString());
    }

    @Override
    public List<MemoListResponseDto> getMemoListV2(UUID requesterId) {
        return memoRepository.findMemoListWithIsMine(requesterId);
    }

    @Override
    public void delete(UUID memoId, UUID memberId) {
        Memo memo = memoRepository.findByIdAndMemberId(memoId, memberId)
                .orElseThrow(() -> new CustomException(ErrorCode.MEMO_ACCESS_DENIED));

        memo.delete();
        memoRepository.save(memo);
    }
}