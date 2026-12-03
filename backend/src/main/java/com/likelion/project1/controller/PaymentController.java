package com.likelion.project1.controller;

import com.likelion.project1.domain.Category;
import com.likelion.project1.dto.CategoryPaymentResponse;
import com.likelion.project1.dto.MonthlyPaymentResponse;
import com.likelion.project1.dto.PaymentCreateRequest;
import com.likelion.project1.dto.PaymentResponse;
import com.likelion.project1.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;

import java.time.YearMonth;
import org.springframework.http.ResponseEntity;
import java.net.URI;
import java.util.List;

@RestController
@RequiredArgsConstructor
@Validated
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    @GetMapping
    public List<PaymentResponse> getAll( @PageableDefault(size = 10, sort = "spentDate", direction = Sort.Direction.DESC) Pageable pageable) {
        return paymentService.getAll(pageable);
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
    public void editPayment(@PathVariable Long paymentId, @RequestBody @Valid PaymentCreateRequest request){
        paymentService.editPayment(paymentId, request);
    }

    @DeleteMapping("/{paymentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePayment(@PathVariable Long paymentId){
        paymentService.deletePayment(paymentId);
    }

    @GetMapping("/monthly")
    public MonthlyPaymentResponse getMonthlyPaymentList(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM") YearMonth month,
            @PageableDefault(size = 10, sort = "spentDate", direction = Sort.Direction.DESC)
            Pageable pageable) {
        return paymentService.getMonthlyPaymentList(month, pageable);
    }

    @GetMapping("/category")
    public CategoryPaymentResponse getCategoryPaymentList(
        @RequestParam Category category,
        @PageableDefault(size = 10, sort = "spentDate", direction = Sort.Direction.DESC) Pageable pageable){
        return paymentService.getCategoryPaymentList(category, pageable);
    }
}