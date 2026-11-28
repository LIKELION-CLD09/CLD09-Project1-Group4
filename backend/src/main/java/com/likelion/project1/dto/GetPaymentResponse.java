package com.likelion.project1.dto;

import lombok.Getter;
import java.time.LocalDateTime;

import com.likelion.project1.common.Category;
import com.likelion.project1.domain.Payment;

@Getter 
public class GetPaymentResponse{
    private final Category category; 
    private final String title;
    private final Long amount;
    private final String userNickname;
    private final LocalDateTime spentDate;
    
    public GetPaymentResponse(Payment p){
        this.category = p.getCategory();
        this.title = p.getTitle();
        this.amount = p.getAmount();
        this.userNickname = p.getUser().getNickname();
        this.spentDate = p.getSpentDate();
    }
};