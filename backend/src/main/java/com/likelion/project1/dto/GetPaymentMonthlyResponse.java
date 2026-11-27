package com.likelion.project1.dto;

import java.time.LocalDateTime;

import com.likelion.project1.domain.Payment;

public record GetPaymentMonthlyResponse(LocalDateTime time, Payment payment){
};