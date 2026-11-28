package com.likelion.project1.controller;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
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
import com.likelion.project1.dto.PageResponse;
import com.likelion.project1.dto.PageResponseCategory;
import com.likelion.project1.dto.PageResponseMonthly;
import com.likelion.project1.dto.PostPaymentRequest;
import com.likelion.project1.security.CustomUserDetails;
import com.likelion.project1.common.ApiResponse;
import com.likelion.project1.common.Category;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    public final PaymentService paymentService;

    @GetMapping
    // PageableDefaults는 기본값일 뿐, 프런트엔드에서 자체적으로 page, size, sort를 보낼 수 있음
    public ApiResponse<PageResponse<GetPaymentResponse>> getPayments(
        @PageableDefault(size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable){
        return ApiResponse.ok(paymentService.listPayments(pageable));
    }
    @GetMapping("/monthly")
    // AuthenticationPrincipal이 미리 설정되어 있어야 하나?
    public ApiResponse<PageResponseMonthly<GetPaymentResponse>> getPaymentsMonthly(@RequestParam String month,
        @PageableDefault(size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable){
            LocalDateTime date = LocalDate.parse(month+"-01", DateTimeFormatter.ofPattern("yyyy-MM-dd")).atStartOfDay();
            return ApiResponse.ok(paymentService.listMonthlyPayments(date, pageable));
    }
    @GetMapping("/category")
    // AuthenticationPrincipal이 미리 설정되어 있어야 하나?
    public ApiResponse<PageResponseCategory<GetPaymentResponse>> getPaymentsCategory(@RequestParam Category category,
        @PageableDefault(size = 10, sort = "category", direction = Sort.Direction.DESC) Pageable pageable){
            return ApiResponse.ok(paymentService.listCategoryPayments(category, pageable));
    }

    @PostMapping
    // 결제내역 추가
    public ApiResponse<Long> addPayment(@AuthenticationPrincipal CustomUserDetails user, @RequestBody PostPaymentRequest request){
        return ApiResponse.ok(paymentService.addPayment(user.getId(), request));
    }

    @PutMapping("/{paymentId}")
    // 결제내역 수정
    public ApiResponse<Void> modifyPayment(@AuthenticationPrincipal CustomUserDetails user, @PathVariable Long paymentId, @RequestBody PostPaymentRequest request){
        paymentService.editPayment(user.getId(), paymentId, request);
        return ApiResponse.ok();
    }

    @DeleteMapping("/{paymentId}")
    public ApiResponse<Void> deletePayment(@AuthenticationPrincipal CustomUserDetails user, @PathVariable Long paymentId){
        paymentService.deletePayment(user.getId(), paymentId);
        return ApiResponse.ok();
    }

    // @PostMapping
    // // 결제내역 추가
    // public ApiResponse<Long> addPayment(@RequestBody PostPaymentRequest request){
    //     return ApiResponse.ok(paymentService.addPayment((long) 1, request));
    // }

    // @PutMapping("/{paymentId}")
    // // 결제내역 수정
    // public ApiResponse<Void> modifyPayment(@PathVariable Long paymentId, @RequestBody PostPaymentRequest request){
    //     paymentService.editPayment((long) 1, paymentId, request);
    //     return ApiResponse.ok();
    // }

    // @DeleteMapping("/{paymentId}")
    // public ApiResponse<Void> deletePayment(@PathVariable Long paymentId){
    //     paymentService.deletePayment((long) 1, paymentId);
    //     return ApiResponse.ok();
    // }
}
