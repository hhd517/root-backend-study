package com.hyedam.instagram.mapper;

import com.hyedam.instagram.memo.dto.MemoListResponseDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface MemoMapper {
    List<MemoListResponseDto> findMemoList(@Param("requesterId") String requesterId);
}