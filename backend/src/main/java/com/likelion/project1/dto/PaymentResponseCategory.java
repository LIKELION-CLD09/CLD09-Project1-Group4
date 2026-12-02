package com.likelion.project1.dto;

import java.util.List;

public record PaymentResponseCategory<T>(
    T category,
    List<PaymentResponse> responses, 
    Long sum
) {
}
