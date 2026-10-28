package com.hyedam.instagram.memo.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.UUID;

public record MemoListResponseDto(
        @Schema(description = "메모 고유 식별자")
        UUID id,

        @Schema(description = "작성자(회원) 고유 식별자")
        UUID memberId,

        @Schema(description = "작성자 닉네임")
        String nickname,

        @Schema(description = "메모 내용")
        String content,

        @Schema(description = "메모 작성 시각")
        LocalDateTime createdAt,

        @Schema(description = "조회 요청자 본인이 작성한 메모인지 여부")
        Boolean isMine) {
}