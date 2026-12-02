package com.likelion.project1.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.likelion.project1.domain.Category;
import com.likelion.project1.domain.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    @Query("SELECT p FROM Payment p WHERE p.deletedAt IS NULL " +
            "AND p.category = :category " +
            "ORDER BY p.category DESC")
    List<Payment> findByCategory(@Param("category") Category category);
}