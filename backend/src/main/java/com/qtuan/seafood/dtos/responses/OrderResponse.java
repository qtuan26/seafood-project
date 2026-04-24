package com.qtuan.seafood.dtos.responses;

import com.qtuan.seafood.enums.OrderStatus;
import com.qtuan.seafood.models.OrderProduct;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;


@JsonInclude(JsonInclude.Include.NON_NULL)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderResponse {

    private String id;

    private String userId;

    private List<OrderProduct> items; // tái sử dụng từ Cart
    private BigDecimal totalPrice;
    private OrderStatus status; // PENDING, PAID, SHIPPED, COMPLETED, CANCELED
    private String orderNumber;
    private String paymentMethod;
    private String address;
    private String customer;
    private String phoneNumber;
    private String emailCustomer;

    private LocalDateTime createdAt;
}
