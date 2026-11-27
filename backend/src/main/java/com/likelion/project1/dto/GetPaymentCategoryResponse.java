package com.likelion.project1.dto;

import com.likelion.project1.common.Category;
import com.likelion.project1.domain.Payment;

public record GetPaymentCategoryResponse(Category category, Payment payment){
};