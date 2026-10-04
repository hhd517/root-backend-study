package com.hyedam.instagram.memo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record MemoCreateRequestDto(
        @Schema(description = "메모 내용", example = "고민 중")
        @NotBlank(message = "메모는 필수입니다.")
        @Size(max = 30, message = "메모는 30자를 넘을 수 없습니다.")
        String content) {
}