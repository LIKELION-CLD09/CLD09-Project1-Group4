package com.likelion.project1.dto;

import com.likelion.project1.domain.Category;
import com.likelion.project1.domain.Payment;

import java.time.LocalDateTime;

public record PaymentResponse(
        Long id,
        Category category,
        String title,
        Long amount,
        LocalDateTime spentDate
) {
    public static PaymentResponse from(Payment payment) {
        return new PaymentResponse(
                payment.getId(),
                payment.getCategory(),
                payment.getTitle(),
                payment.getAmount(),
                payment.getSpentDate()
        );
    }
}
