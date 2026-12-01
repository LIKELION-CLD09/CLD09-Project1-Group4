package com.likelion.project1.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.likelion.project1.domain.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    
}
