package com.likelion.project1.dto;

import java.util.List;

public record MonthlyPaymentResponse (
        String month,
        Long totalAmount,
        List<PaymentResponse> payments
) {}
