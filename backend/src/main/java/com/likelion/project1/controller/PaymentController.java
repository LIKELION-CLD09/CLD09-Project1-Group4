package com.likelion.project1.controller;

import com.likelion.project1.domain.Category;
import com.likelion.project1.dto.PaymentResponse;
import com.likelion.project1.dto.PaymentResponseCategory;
import com.likelion.project1.dto.PutPaymentRequest;
import com.likelion.project1.service.PaymentService;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    @GetMapping
    public List<PaymentResponse> getAll() {
        return paymentService.getAll();
    }

    @GetMapping("/{category}")
    public PaymentResponseCategory getByCategory(@PathVariable Category category){
        return paymentService.getAllByCategory(category);
    }

    @PutMapping("/{paymentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void editPayment(@PathVariable Long paymentId, @RequestBody PutPaymentRequest request){
        paymentService.editPayment(paymentId, request);
    }
}
