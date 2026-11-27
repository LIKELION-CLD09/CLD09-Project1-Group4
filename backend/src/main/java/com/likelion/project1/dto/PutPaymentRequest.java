package com.likelion.project1.dto;

import java.time.LocalDateTime;

import com.likelion.project1.common.Category;
import com.likelion.project1.domain.User;

public record PutPaymentRequest(Category category, String title, LocalDateTime spentDate, Long amount, User user) {
}
