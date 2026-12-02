package com.likelion.project1.dto;

import com.likelion.project1.domain.Category;

import java.util.List;

public record PaymentResponseCategory(
    Category category,
    List<PaymentResponse> responses, 
    Long sum
) {
}
