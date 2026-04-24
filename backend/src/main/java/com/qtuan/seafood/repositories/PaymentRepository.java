package com.qtuan.seafood.repositories;

import com.qtuan.seafood.models.Payment;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface PaymentRepository extends MongoRepository<Payment,String> {
    Optional<Payment> findByOrderId(String orderId);
    Optional<Payment> findByStripeSessionId(String sesstionId);
}
