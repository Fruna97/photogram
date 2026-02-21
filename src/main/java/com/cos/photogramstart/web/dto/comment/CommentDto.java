package com.cos.photogramstart.web.dto.comment;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

// NotNull : null 체크
// NotEmpty : "", null 체크
// NotBlank : "", 공백 문자열, null 체크

@Data
public class CommentDto {
    @NotBlank
    private String content;
    @NotNull
    // int 타입은 Validation 체크를 못해줌
    private Integer imageId;

    // toEntity가 필요 없음
}