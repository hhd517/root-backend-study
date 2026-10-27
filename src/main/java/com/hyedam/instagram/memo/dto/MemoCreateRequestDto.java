package com.hyedam.instagram.memo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record MemoCreateRequestDto(
        @Schema(description = "작성자 ID", example = "550e8400-e29b-41d4-a716-446655440000")
        @NotNull(message = "회원 ID는 필수입니다.")
        UUID memberId,

        @Schema(description = "메모 내용", example = "고민 중")
        @NotBlank(message = "메모는 필수입니다.")
        @Size(max = 30, message = "메모는 30자를 넘을 수 없습니다.")
        String content) {
}