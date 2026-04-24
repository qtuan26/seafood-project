package com.qtuan.seafood.services;

import com.qtuan.seafood.dtos.responses.PaymentResponse;
import com.qtuan.seafood.enums.PaymentMethod;
import com.qtuan.seafood.enums.PaymentStatus;

public interface PaymentService {
    public PaymentResponse createPayment(String orderId, PaymentMethod method);
    public PaymentResponse getPaymentByOrder(String orderId);
    public PaymentResponse updateStatus(String paymentId, PaymentStatus status);
    public PaymentResponse handleStripeCallback(String stripeSessionId);
}
