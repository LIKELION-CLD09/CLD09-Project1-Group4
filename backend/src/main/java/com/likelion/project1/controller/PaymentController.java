package com.likelion.project1.controller;

import com.likelion.project1.dto.PaymentResponse;
import com.likelion.project1.dto.PutPaymentRequest;
import com.likelion.project1.service.PaymentService;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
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

    // TODO: Controller return type 통일 (단순 JSON or ResponseEntity or ResponseEntity wrapper)
    @PutMapping("/{paymentId}")
    public ResponseEntity<Void> editPayment(@PathVariable Long paymentId, @RequestBody PutPaymentRequest request){
        paymentService.editPayment(paymentId, request);
        return ResponseEntity.ok(null);
    }
}
