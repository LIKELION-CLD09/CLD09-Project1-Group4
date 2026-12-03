package com.likelion.project1.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.likelion.project1.domain.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    @Query("""
            SELECT p FROM Payment p
            WHERE p.deletedAt IS NULL
            """)
    Page<Payment> findAllByDeletedFalse(Pageable pageable);
}