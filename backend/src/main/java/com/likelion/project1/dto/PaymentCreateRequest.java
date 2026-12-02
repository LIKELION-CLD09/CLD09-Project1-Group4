package com.likelion.project1.dto;

import com.likelion.project1.domain.Category;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record PaymentCreateRequest (
        @NotNull(message = "카테고리는 필수입니다.")
        Category category,

        @Size(max = 32, message = "제목은 32자 이하로 입력해주세요.")
        String title,

        @NotNull(message = "금액은 필수입니다.")
        @Positive(message = "금액은 0보다 커야 합니다.")
        Long amount,

        @NotBlank(message = "지출 날짜는 필수입니다.")
        LocalDateTime spentDate
) {}
