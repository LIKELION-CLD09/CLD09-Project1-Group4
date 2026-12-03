package com.likelion.project1.dto;

import com.likelion.project1.domain.Category;

import java.util.List;

public record CategoryPaymentResponse(
    Category category,
    Long sum, 
    List<PaymentResponse> responses
) {
}
