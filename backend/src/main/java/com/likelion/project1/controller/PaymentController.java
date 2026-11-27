package com.likelion.project1.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {
    @GetMapping
    // AuthenticationPrincipal이 미리 설정되어 있어야 하나?
    public ResponseEntity<String> getPayments(RequestBody){
        return null;
    }

    @PostMapping
    // 결제내역 추가
    public ResponseEntity<String> addPayment(){
        return null;
    }

    @PutMapping("/{paymentId}")
    // 결제내역 수정
    public ResponseEntity<String> modifyPayment(){
        return null;
    }

    @DeleteMapping("/{paymentId}")
    public ResponseEntity<String> deletePayment(){
        return null;
    }
}
