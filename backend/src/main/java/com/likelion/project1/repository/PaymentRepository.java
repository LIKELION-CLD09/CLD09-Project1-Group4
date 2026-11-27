package com.likelion.project1.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;

import com.likelion.project1.domain.Payment;

// TODO: Repositories should be interfaces to extend JpaRepository
public interface PaymentRepository extends JpaRepository<Payment, Long>{
    public 
}
