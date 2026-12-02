package com.likelion.project1.service;

import com.likelion.project1.dto.MonthlyPaymentResponse;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.likelion.project1.domain.Payment;
import com.likelion.project1.dto.PutPaymentRequest;
import com.likelion.project1.repository.PaymentRepository;
import com.likelion.project1.dto.PaymentResponse;

import java.time.LocalDateTime;
import java.time.YearMonth;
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

    public MonthlyPaymentResponse getMonthlyPaymentList(YearMonth month, int page,int size) {
        LocalDateTime start = month.atDay(1).atStartOfDay();
        LocalDateTime end = month.plusMonths(1).atDay(1).atStartOfDay();

        Pageable pageable = PageRequest.of(page - 1, size, Sort.by(Sort.Direction.DESC, "spentDate"));

        List<PaymentResponse> payments = paymentRepository.findByMonthAndDeletedFalse(start, end, pageable)
                .map(PaymentResponse::from)
                .getContent();

        Long totalAmount = paymentRepository.sumAmountByMonthAndDeletedFalse(start, end);

        return new MonthlyPaymentResponse(month.toString(), totalAmount, payments);
    }

}