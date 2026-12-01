package com.likelion.project1.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.likelion.project1.dto.PutPaymentRequest;
import com.likelion.project1.service.PaymentService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import lombok.RequiredArgsConstructor;

@RestController 
@RequiredArgsConstructor
@RequestMapping("/api/payments")
public class PaymentController {
    private final PaymentService paymentService;

    @PutMapping("/{paymentId}")
    public ResponseEntity<Void> editPayment(@PathVariable Long paymentId, @RequestBody PutPaymentRequest request){
        paymentService.editPayment(paymentId, request);
        return ResponseEntity.ok(null);
    }
}
