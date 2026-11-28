package com.likelion.project1.service;

import com.likelion.project1.repository.PaymentRepository;
import com.likelion.project1.repository.UserRepository;
import com.likelion.project1.common.Category;
import com.likelion.project1.domain.Payment;
import com.likelion.project1.domain.User;
import com.likelion.project1.dto.GetPaymentResponse;
import com.likelion.project1.dto.PageResponse;
import com.likelion.project1.dto.PageResponseCategory;
import com.likelion.project1.dto.PageResponseMonthly;
import com.likelion.project1.dto.PostPaymentRequest;

import com.likelion.project1.common.exception.*;

import java.time.LocalDateTime;
import java.time.temporal.TemporalAdjusters;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor 
public class PaymentService {
    private final PaymentRepository paymentRepository;
    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public PageResponse<GetPaymentResponse> listPayments(Pageable pageable) {
        Page<Payment> payments = paymentRepository.findByDeletedFalse(pageable);
        return new PageResponse<>(payments, GetPaymentResponse::new);
    }

    @Transactional(readOnly = true)
    public PageResponseCategory<GetPaymentResponse> listCategoryPayments(Category category, Pageable pageable) {
        Page<Payment> payments = (category == null) ?
        paymentRepository.findByDeletedFalse(pageable) : 
        paymentRepository.findByCategory(category, pageable);
        return new PageResponseCategory<>(category, payments, GetPaymentResponse::new);
    }

    @Transactional(readOnly = true)
    public PageResponseMonthly<GetPaymentResponse> listMonthlyPayments(LocalDateTime date, Pageable pageable) {
        Page<Payment> payments = (date == null) ?
        paymentRepository.findByDeletedFalse(pageable) : 
        paymentRepository.findByMonth(date.with(TemporalAdjusters.firstDayOfMonth())
        , date.with(TemporalAdjusters.lastDayOfMonth()), pageable);
        return new PageResponseMonthly<>(date, payments, GetPaymentResponse::new);
    }

    @Transactional
    public Long addPayment(Long userId, PostPaymentRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("사용자를 찾을 수 없습니다."));
        Payment payment = Payment.builder()
                .category(request.category())
                .title(request.title())
                .amount(request.amount())
                .user(user)
                .spentDate(request.spentDate())
                .build();
        return paymentRepository.save(payment).getId();
    }

    @Transactional 
    public void editPayment(Long userId, Long paymentId, PostPaymentRequest request) {
        Payment payment = findActive(paymentId);
        checkOwner(payment, userId);
        payment.update(request);
    }

    @Transactional 
    public void deletePayment(Long userId, Long paymentId) {
        Payment payment = findActive(paymentId);
        checkOwner(payment, userId);
        payment.setDeletedAt(LocalDateTime.now());                       // 소프트 삭제
    }
    
    @Transactional 
    private Payment findActive(Long id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("게시물을 찾을 수 없습니다."));
        if (payment.isDeleted()) throw new NotFoundException("삭제된 게시물입니다.");
        return payment;
    }

    @Transactional 
    // 소유자 또는 ADMIN 검증
    private void checkOwner(Payment payment, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("사용자를 찾을 수 없습니다."));
        boolean isOwner = payment.getUser().equals(user);
        if (!isOwner) {
            throw new ForbiddenException("본인 게시물만 수정/삭제할 수 있습니다.");
        }
    }
}
