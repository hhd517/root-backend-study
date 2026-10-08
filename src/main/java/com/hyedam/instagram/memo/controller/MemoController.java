package com.hyedam.instagram.memo.controller;

import com.hyedam.instagram.global.common.ApiResponse;
import com.hyedam.instagram.memo.dto.MemoCreateRequestDto;
import com.hyedam.instagram.memo.dto.MemoResponseDto;
import com.hyedam.instagram.memo.entity.Memo;
import com.hyedam.instagram.memo.service.MemoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.UUID;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Memo", description = "메모 API")
@RestController
@RequestMapping("/api/v1/members/{memberId}/memos")
@RequiredArgsConstructor
public class MemoController {

    private final MemoService memoService;

    @Operation(summary = "메모 작성")
    @PostMapping
    public ResponseEntity<ApiResponse<MemoResponseDto>> createMemo(@PathVariable UUID memberId, @Valid @RequestBody MemoCreateRequestDto requestDto) {
        Memo memo = memoService.create(memberId, requestDto.content());
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(MemoResponseDto.from(memo)));
    }

    @Operation(summary = "메모 조회")
    @GetMapping
    public ResponseEntity<ApiResponse<MemoResponseDto>> getMemo(@PathVariable UUID memberId) {
        Memo memo = memoService.getMemo(memberId);
        return ResponseEntity.ok(ApiResponse.success(MemoResponseDto.from(memo)));
    }

    @Operation(summary = "메모 삭제")
    @DeleteMapping("/{memoId}")
    public ResponseEntity<ApiResponse<Void>> deleteMemo(@PathVariable UUID memoId, @PathVariable UUID memberId) {
        memoService.delete(memoId, memberId);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}