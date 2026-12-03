package com.likelion.project1.service;

import com.likelion.project1.domain.Category;

import com.likelion.project1.dto.MonthlyPaymentResponse;
import org.springframework.data.domain.Pageable;
import com.likelion.project1.domain.Payment;
import com.likelion.project1.dto.PaymentCreateRequest;
import com.likelion.project1.dto.PaymentResponse;
import com.likelion.project1.dto.CategoryPaymentResponse;
import com.likelion.project1.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.List;


@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PaymentService {
    private final PaymentRepository paymentRepository;

    public List<PaymentResponse> getAll(Pageable pageable) {
        return paymentRepository.findAllByDeletedFalse(pageable)
                .map(PaymentResponse::from)
                .getContent();
    }

    @Transactional
    public void editPayment(Long paymentId, PaymentCreateRequest putPaymentRequest){
        Payment payment = checkIfPaymentExists(paymentId);
        payment.update(putPaymentRequest);
    }

    @Transactional
    public void deletePayment(Long paymentId){
        Payment payment = checkIfPaymentExists(paymentId);
        payment.delete();
    }

    // TODO: Exception handling 방법을 정하지 않음
    private Payment checkIfPaymentExists(Long id){
        return paymentRepository.findById(id).get();
    }

    @Transactional
    public PaymentResponse create(PaymentCreateRequest request) {
        Payment payment = Payment.builder()
                .userId(1L)     // TODO: 로그인 구현 후 실제 사용자 id로 변경
                .category(request.category())
                .title(request.title())
                .amount(request.amount())
                .spentDate((request.spentDate()))
                .build();
        return PaymentResponse.from(paymentRepository.save(payment));
    }

    public MonthlyPaymentResponse getMonthlyPaymentList(YearMonth month, Pageable pageable) {
        LocalDateTime start = month.atDay(1).atStartOfDay();
        LocalDateTime end = month.plusMonths(1).atDay(1).atStartOfDay();

        List<PaymentResponse> payments = paymentRepository.findByMonthAndDeletedFalse(start, end, pageable)
                .map(PaymentResponse::from)
                .getContent();

        Long totalAmount = paymentRepository.sumAmountByMonthAndDeletedFalse(start, end);

        return new MonthlyPaymentResponse(month.toString(), totalAmount, payments);
    }

    public CategoryPaymentResponse getCategoryPaymentList(Category category, Pageable pageable) {
        List<PaymentResponse> payments = paymentRepository.findByCategoryAndDeletedFalse(category, pageable)
                .map(PaymentResponse::from)
                .getContent();
        long totalAmount = paymentRepository.sumAmountByCategoryAndDeletedFalse(category);
        return new CategoryPaymentResponse(category, totalAmount, payments);
    }
}