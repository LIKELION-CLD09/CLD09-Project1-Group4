package com.likelion.project1.repository;

import java.time.LocalDateTime;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import com.likelion.project1.common.Category;
import com.likelion.project1.domain.Payment;

// TODO: Repositories should be interfaces to extend JpaRepository
public interface PaymentRepository extends JpaRepository<Payment, Long>{
    @Query("SELECT p FROM Payment p WHERE p.deleted IS NULL")
    Page<Payment> findByDeletedFalse(Pageable pageable);
    
    @Query("SELECT p FROM Payment p WHERE p.deleted IS NULL " +
            "AND p.category LIKE %:category% " +
            "ORDER BY p.category DESC")
    Page<Payment> findByCategory(@Param("category") Category category, Pageable pageable);

    @Query("SELECT p FROM Payment p WHERE p.setDeletedAt IS NULL " +
           "WHERE p.spentDate >= :startOfMonth AND p.spentDate < :nextMonth")
    Page<Payment> findByMonth(@Param("startOfMonth") LocalDateTime startOfMonth, @Param("nextMonth") LocalDateTime nextMonth, Pageable pageable);
}
