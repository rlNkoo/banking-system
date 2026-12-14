package com.rlnkoo.transactionservice.service;

import com.rlnkoo.transactionservice.dto.TransactionResponse;
import com.rlnkoo.transactionservice.dto.TransferRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    public TransactionResponse transfer(TransferRequest request) {
        return null;
    }

    public TransactionResponse getTransaction(String transactionId) {
        return null;
    }

    public List<TransactionResponse> getTransactionHistory(String accountNumber) {
        return null;
    }

    public TransactionResponse verifyOTP(String transactionId, String otp) {
        return null;
    }
}
