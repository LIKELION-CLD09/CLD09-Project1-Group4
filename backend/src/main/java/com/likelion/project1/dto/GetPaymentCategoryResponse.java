package com.likelion.project1.dto;

import com.likelion.project1.Category;
import com.likelion.project1.domain.Payment;

public record GetPaymentCategoryResponse(Category time, Payment[] payments){
};