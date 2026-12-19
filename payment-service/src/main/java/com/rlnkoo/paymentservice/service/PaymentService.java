package com.rlnkoo.paymentservice.service;

import com.rlnkoo.paymentservice.dto.CreatePaymentRequest;
import com.rlnkoo.paymentservice.dto.PaymentOrderResponse;
import com.rlnkoo.paymentservice.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@Slf4j
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;

    private static final String PAYMENT_COMPLETED_TOPIC = "payment.completed";
    private static final String PAYMENT_FAILED_TOPIC = "payment.failed";

    public PaymentOrderResponse createPaymentOrder(CreatePaymentRequest request) {
        return null;
    }

    public void handleWebhook(Map<String, Object> payload) {


    }
}
