package com.likelion.project1.repository;

import org.hibernate.annotations.SQLRestriction;
import org.springframework.data.jpa.repository.JpaRepository;

import com.likelion.project1.domain.Payment;

@SQLRestriction("deleted_at IS NULL")
public interface PaymentRepository extends JpaRepository<Payment, Long> {
}