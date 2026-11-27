package com.likelion.project1.dto;

import com.likelion.project1.Category;
import com.likelion.project1.domain.User;

public record PostPaymentRequest(Category category, String title, Long amount, User user) {
    
}
