package com.likelion.project1.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.hibernate.annotations.SQLRestriction;
import org.springframework.data.jpa.repository.JpaRepository;

import com.likelion.project1.domain.Payment;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;

@SQLRestriction("deleted_at IS NULL")
public interface PaymentRepository extends JpaRepository<Payment, Long> {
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
            WHERE p.spentDate >= :start
            AND p.spentDate < :end
            ANd p.deletedAt IS NULL
            """)
    Long sumAmountByMonthAndDeletedFalse(@Param("start") LocalDateTime start,
                                         @Param("end") LocalDateTime end);
}