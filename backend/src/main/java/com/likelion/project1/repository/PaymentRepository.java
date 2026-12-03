package com.likelion.project1.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.likelion.project1.domain.Category;
import com.likelion.project1.domain.Payment;

import java.time.LocalDateTime;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    @Query("""
            SELECT p FROM Payment p
            WHERE p.deletedAt IS NULL
            """)
    Page<Payment> findAllByDeletedFalse(Pageable pageable);

    @Query("""
            SELECT p FROM Payment p
            WHERE p.category = :category
            AND p.deletedAt IS NULL
            """)
    Page<Payment> findByCategoryAndDeletedFalse(@Param("category") Category category,
                                                Pageable pageable);
    
    @Query("""
            SELECT p FROM Payment p
            WHERE p.spentDate >= :start
            AND p.spentDate < :end
            AND p.deletedAt IS NULL
            """)
    Page<Payment> findByMonthAndDeletedFalse(@Param("start")LocalDateTime start,
                                              @Param("end") LocalDateTime end,
                                              Pageable pageable);

    @Query("""
            SELECT COALESCE(SUM(p.amount), 0)
            FROM Payment p
            WHERE p.category = :category
            AND p.deletedAt IS NULL
            """)
    Long sumAmountByCategoryAndDeletedFalse(@Param("category") Category category);

    @Query("""
            SELECT COALESCE(SUM(p.amount), 0)
            FROM Payment p
            WHERE p.spentDate >= :start
            AND p.spentDate < :end
            AND p.deletedAt IS NULL
            """)
    Long sumAmountByMonthAndDeletedFalse(@Param("start") LocalDateTime start,
                                         @Param("end") LocalDateTime end);
}