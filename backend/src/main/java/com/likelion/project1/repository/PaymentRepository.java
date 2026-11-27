package com.likelion.project1.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;

import com.likelion.project1.domain.Payment;

public class PaymentRepository extends JpaRepository<Payment, Long>{
}
