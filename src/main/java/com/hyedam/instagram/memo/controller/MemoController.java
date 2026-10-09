package com.hyedam.instagram.memo.controller;

import com.hyedam.instagram.global.common.ApiResponse;
import com.hyedam.instagram.global.common.ResponseUtil;
import com.hyedam.instagram.memo.dto.MemoCreateRequestDto;
import com.hyedam.instagram.memo.dto.MemoResponseDto;
import com.hyedam.instagram.memo.entity.Memo;
import com.hyedam.instagram.memo.service.MemoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.Comparator;
import java.util.List;
import java.util.UUID;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Memo", description = "메모 API")
@RestController
@RequestMapping("/api/v1/memos")
public class MemoController {

    private final MemoService memoService;

    @Operation(summary = "메모 작성")
    @PostMapping
    public ResponseEntity<ApiResponse<MemoResponseDto>> createMemo(@Valid @RequestBody MemoCreateRequestDto requestDto) {
        Memo memo = memoService. create(requestDto.memberId(), requestDto.content());
        return ResponseUtil.created(MemoResponseDto.from(memo));
    }

    @Operation(summary = "메모 조회")
    @GetMapping
    public ResponseEntity<ApiResponse<MemoResponseDto>> getMemo(@RequestParam UUID memberId) {
        Memo memo = memoService.getMemo(memberId);
        return ResponseUtil.ok(MemoResponseDto.from(memo));
    }

    @Operation(summary = "메모 목록 조회")
    @GetMapping("/list")
    public ResponseEntity<ApiResponse<List<MemoResponseDto>>> getMemoList(@RequestParam UUID memberId) {
        List<MemoResponseDto> response = memoService.getMemoList().stream()
                .map(memo -> MemoResponseDto.from(memo, memberId))
                .sorted(Comparator.comparing(MemoResponseDto::isMine).reversed())
                .toList();
        return ResponseUtil.ok(response);
    }

    @Operation(summary = "메모 삭제")
    @DeleteMapping("/{memoId}")
    public ResponseEntity<ApiResponse<Void>> deleteMemo(@PathVariable UUID memoId, @RequestParam UUID memberId) {
        memoService.delete(memoId, memberId);
        return ResponseUtil.ok(null);
    }

    public MemoController(MemoService memoService) {
        this.memoService = memoService;
    }
}