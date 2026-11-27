package com.likelion.project1.controller;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.likelion.project1.service.PaymentService;
import com.likelion.project1.dto.GetPaymentResponse;
import com.likelion.project1.dto.PostPaymentRequest;
import com.likelion.project1.dto.PutPaymentRequest;
import com.likelion.project1.dto.GetPaymentMonthlyResponse;
import com.likelion.project1.Category;
import com.likelion.project1.domain.User;
import com.likelion.project1.dto.GetPaymentCategoryResponse;

import java.time.LocalDateTime;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    public final PaymentService paymentService;

    @GetMapping
    // AuthenticationPrincipal이 미리 설정되어 있어야 하나?
    // TODO: RequestParam으로 받기
    public ResponseEntity<PageResponse<GetPaymentResponse>> getPayments(
        @PageableDefault(size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable){
        PageResponse<GetPaymentResponse> response = paymentService.listPayments();
        return null;
    }
    @GetMapping("/monthly")
    // AuthenticationPrincipal이 미리 설정되어 있어야 하나?
    public ResponseEntity<String> getPaymentsMonthly(@RequestParam LocalDateTime date,
        @PageableDefault(size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable){
            PageResponse<GetPaymentCategoryResponse> response = paymentService.listMonthlyPayments();
            return null;
    }
    @GetMapping("/category")
    // AuthenticationPrincipal이 미리 설정되어 있어야 하나?
    public ResponseEntity<PageResponse<GetPaymentCategoryResponse>> getPaymentsCategory(@RequestParam Category category,
        @PageableDefault(size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable){
            PageResponse<GetPaymentCategoryResponse> response = paymentService.listCategoryPayments();
            return null;
    }

    @PostMapping
    // 결제내역 추가
    public ResponseEntity<Long> addPayment(User user, @RequestBody PostPaymentRequest request){
        return new ResponseEntity<Long>(paymentService.addPayment(user.getId(), request), 201);
    }

    @PutMapping("/{paymentId}")
    // 결제내역 수정
    public ResponseEntity<Void> modifyPayment(User user, @PathVariable Long paymentId, @RequestBody PutPaymentRequest request){
        return new ResponseEntity<Void>(paymentService.editPayment(user.getId(), paymentId, request), 204);
    }

    @DeleteMapping("/{paymentId}")
    public ResponseEntity<Void> deletePayment(User user, @PathVariable Long paymentId){
        return new ResponseEntity<Void>(paymentService.deletePayment(user.getId(), paymentId), 200);
    }
}
