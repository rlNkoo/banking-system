package com.rlnkoo.paymentservice.repository;

import com.rlnkoo.paymentservice.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, String> {
}
