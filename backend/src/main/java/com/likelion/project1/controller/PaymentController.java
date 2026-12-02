package com.likelion.project1.controller;

import com.likelion.project1.dto.PaymentCreateRequest;
import com.likelion.project1.dto.PaymentResponse;
import com.likelion.project1.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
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

    @PostMapping
    public ResponseEntity<PaymentResponse> create(@RequestBody @Valid
                                                  PaymentCreateRequest request) {
        PaymentResponse response = paymentService.create(request);
        return ResponseEntity
                .created(URI.create("/api/paymnets/" + response.id()))
                .body(response);
    }
}
