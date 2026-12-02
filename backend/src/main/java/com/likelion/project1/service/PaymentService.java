package com.likelion.project1.service;

import com.likelion.project1.domain.Category;

import com.likelion.project1.domain.Payment;
import com.likelion.project1.dto.PaymentCreateRequest;
import com.likelion.project1.dto.PaymentResponse;
import com.likelion.project1.dto.PaymentResponseCategory;
import com.likelion.project1.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.likelion.project1.dto.PutPaymentRequest;
import java.util.List;


@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PaymentService {
    private final PaymentRepository paymentRepository;

    public List<PaymentResponse> getAll() {
        return paymentRepository.findAll()
                .stream()
                .map(PaymentResponse::from)
                .toList();
    }

    public PaymentResponseCategory<Category> getAllByCategory(Category category){
        List<PaymentResponse> payments = paymentRepository.findByCategory(category)
                .stream()
                .map(PaymentResponse::from)
                .toList();
        long sumOfCategory = paymentRepository.findByCategory(category)
                .stream()
                .mapToLong(Payment::getAmount)
                .sum();
        return new PaymentResponseCategory<>(category, payments, sumOfCategory);
    }

    @Transactional
    public void editPayment(Long paymentId, PutPaymentRequest putPaymentRequest){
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
}