package com.likelion.project1.dto;

import java.time.LocalDateTime;

import com.likelion.project1.common.Category;

public record PostPaymentRequest(Category category, String title, Long amount, LocalDateTime spentDate) {
}
