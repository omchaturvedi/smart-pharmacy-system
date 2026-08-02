package com.pharmacy.service;

import com.pharmacy.dto.PaymentRequest;
import com.pharmacy.model.Payment;

public interface PaymentService {
    Payment processPayment(PaymentRequest request);
    Payment findByOrderId(Long orderId);
}
