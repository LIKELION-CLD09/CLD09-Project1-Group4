package com.likelion.project1.dto;

import java.time.LocalDate;
import com.likelion.project1.domain.Payment;

public record GetPaymentMonthlyResponse(LocalDate time, Payment[] payments){
};