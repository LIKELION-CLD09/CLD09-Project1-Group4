package com.likelion.project1.controller;

import com.likelion.project1.domain.Category;
import com.likelion.project1.dto.PaymentCreateRequest;
import com.likelion.project1.dto.PaymentResponse;
import com.likelion.project1.dto.PaymentResponseCategory;
import com.likelion.project1.dto.PutPaymentRequest;
import com.likelion.project1.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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

    @GetMapping("/category")
    public PaymentResponseCategory<Category> getByCategory(@PathVariable Category category){
        return paymentService.getAllByCategory(category);
    }

    @PostMapping
    public ResponseEntity<PaymentResponse> create(@RequestBody @Valid
                                                  PaymentCreateRequest request) {
        PaymentResponse response = paymentService.create(request);
        return ResponseEntity
                .created(URI.create("/api/payments/" + response.id()))
                .body(response);
    }

    @PutMapping("/{paymentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void editPayment(@PathVariable Long paymentId, @RequestBody PutPaymentRequest request){
        paymentService.editPayment(paymentId, request);
    }

    @DeleteMapping("/{paymentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePayment(@PathVariable Long paymentId){
        paymentService.deletePayment(paymentId);
    }
}
