package com.likelion.project1.dto;

import java.time.LocalDateTime;

import com.likelion.project1.domain.Category;

public record PutPaymentRequest (Category category, String title, Long amount, LocalDateTime date){}
