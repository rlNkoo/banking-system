package com.rlnkoo.transactionservice.repository;

import com.rlnkoo.transactionservice.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction,String> {
}
