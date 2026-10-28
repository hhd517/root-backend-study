package com.hyedam.instagram.memo.controller;

import com.hyedam.instagram.global.common.ApiResponse;
import com.hyedam.instagram.global.common.ResponseUtil;
import com.hyedam.instagram.global.config.SwaggerConfig;
import com.hyedam.instagram.global.session.SessionContext;
import com.hyedam.instagram.memo.dto.MemoCreateRequestDto;
import com.hyedam.instagram.memo.dto.MemoListResponseDto;
import com.hyedam.instagram.memo.dto.MemoResponseDto;
import com.hyedam.instagram.memo.entity.Memo;
import com.hyedam.instagram.memo.service.MemoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.Comparator;
import java.util.List;
import java.util.UUID;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Memo", description = "메모 API")
@SecurityRequirement(name = SwaggerConfig.SESSION_KEY)
@RestController
@RequestMapping("/api/v1/memos")
public class MemoController {

    private final MemoService memoService;

    @Operation(summary = "메모 작성", description = "로그인한 본인 명의로 메모를 작성한다.")
    @PostMapping
    public ResponseEntity<ApiResponse<MemoResponseDto>> createMemo(@Valid @RequestBody MemoCreateRequestDto requestDto) {
        UUID memberId = SessionContext.requireMemberId();
        Memo memo = memoService.create(memberId, requestDto.content());
        return ResponseUtil.created(MemoResponseDto.from(memo));
    }

    @Operation(summary = "메모 조회", description = "로그인한 본인의 메모를 조회한다.")
    @GetMapping
    public ResponseEntity<ApiResponse<MemoResponseDto>> getMemo() {
        UUID memberId = SessionContext.requireMemberId();
        Memo memo = memoService.getMemo(memberId);
        return ResponseUtil.ok(MemoResponseDto.from(memo));
    }

    @Operation(summary = "메모 목록 조회", description = "전체 메모 목록을 조회하며, 로그인한 본인의 메모가 맨 앞에 온다.")
    @GetMapping("/list")
    public ResponseEntity<ApiResponse<List<MemoResponseDto>>> getMemoList() {
        UUID memberId = SessionContext.requireMemberId();
        List<MemoResponseDto> response = memoService.getMemoList().stream()
                .map(memo -> MemoResponseDto.from(memo, memberId))
                .sorted(Comparator.comparing(MemoResponseDto::isMine).reversed())
                .toList();
        return ResponseUtil.ok(response);
    }

    @Operation(summary = "메모 목록 조회 (MyBatis)", description = "MyBatis 기반으로 메모 목록을 조회하며, 로그인한 본인의 메모가 맨 앞에 온다.")
    @GetMapping("/list/v1")
    public ResponseEntity<ApiResponse<List<MemoListResponseDto>>> getMemoListV1() {
        UUID memberId = SessionContext.requireMemberId();
        return ResponseUtil.ok(memoService.getMemoListV1(memberId));
    }

    @Operation(summary = "메모 목록 조회 (JPQL)", description = "JPQL 기반으로 메모 목록을 조회하며, 로그인한 본인의 메모가 맨 앞에 온다.")
    @GetMapping("/list/v2")
    public ResponseEntity<ApiResponse<List<MemoListResponseDto>>> getMemoListV2() {
        UUID memberId = SessionContext.requireMemberId();
        return ResponseUtil.ok(memoService.getMemoListV2(memberId));
    }

    @Operation(summary = "메모 삭제", description = "로그인한 본인이 작성한 메모만 삭제할 수 있다.")
    @DeleteMapping("/{memoId}")
    public ResponseEntity<ApiResponse<Void>> deleteMemo(@PathVariable UUID memoId) {
        UUID memberId = SessionContext.requireMemberId();
        memoService.delete(memoId, memberId);
        return ResponseUtil.ok(null);
    }

    public MemoController(MemoService memoService) {
        this.memoService = memoService;
    }
}