package com.likelion.project1.controller;

import com.likelion.project1.dto.MonthlyPaymentResponse;
import com.likelion.project1.dto.PaymentResponse;
import com.likelion.project1.dto.PutPaymentRequest;
import com.likelion.project1.service.PaymentService;
import lombok.RequiredArgsConstructor;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import jakarta.validation.constraints.Min;
import org.springframework.web.bind.annotation.*;

import java.time.YearMonth;
import java.util.List;

@RestController
@RequiredArgsConstructor
@Validated
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    @GetMapping
    public List<PaymentResponse> getAll() {
        return paymentService.getAll();
    }

    @PutMapping("/{paymentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void editPayment(@PathVariable Long paymentId, @RequestBody PutPaymentRequest request){
        paymentService.editPayment(paymentId, request);
    }

    @GetMapping("/monthly")
    public MonthlyPaymentResponse getMonthlyPaymentList(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM") YearMonth month,
            @RequestParam(defaultValue = "1") @Min(1) int page,
            @RequestParam(defaultValue = "10") @Min(1) int size) {
        return paymentService.getMonthlyPaymentList(month, page, size);
    }
}
