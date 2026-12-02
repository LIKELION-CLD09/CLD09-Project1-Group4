package com.likelion.project1.service;

import com.likelion.project1.domain.Category;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.likelion.project1.domain.Payment;
import com.likelion.project1.dto.PutPaymentRequest;
import com.likelion.project1.repository.PaymentRepository;
import com.likelion.project1.dto.PaymentResponse;
import java.util.List;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PaymentService {
    private final PaymentRepository paymentRepository;

    @Transactional(readOnly = true)
    public List<PaymentResponse> getAll() {
        return paymentRepository.findAll()
                .stream()
                .map(PaymentResponse::from)
                .toList();
    }

    public List<PaymentResponse> getAllByCategory(Category category){
        return paymentRepository.findByCategory(category)
                .stream()
                .map(PaymentResponse::from)
                .toList();
    }

    @Transactional 
    public void editPayment(Long paymentId, PutPaymentRequest putPaymentRequest){
        Payment payment = checkIfPaymentExists(paymentId);
        payment.update(putPaymentRequest);
    }

    // TODO: Exception handling 방법을 정하지 않음
    private Payment checkIfPaymentExists(Long id){
        Payment payment = paymentRepository.findById(id).get();
        return payment;
    }
}