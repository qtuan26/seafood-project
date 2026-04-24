package com.qtuan.seafood.mappers;

import com.qtuan.seafood.dtos.responses.OrderResponse;
import com.qtuan.seafood.enums.PaymentMethod;
import com.qtuan.seafood.exception.ErrorCode;
import com.qtuan.seafood.exception.ErrorException;
import com.qtuan.seafood.models.Order;
import com.qtuan.seafood.models.User;
import com.qtuan.seafood.repositories.PaymentRepository;
import com.qtuan.seafood.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderMapper {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private UserRepository userRepository;

    public OrderResponse mapperToOrderResponse(Order order){
        String paymentMethod;

        if(order.getPaymentMethod() != null && order.getPaymentMethod().equals(PaymentMethod.CARD)){
            paymentMethod = "Tín dụng";
        }else{
            paymentMethod = "Tiền mặt";
        }

        User user = userRepository.findById(order.getUserId())
                .orElseThrow(() -> new ErrorException(ErrorCode.USER_NOT_FOUND));


        return OrderResponse.builder()
                .id(order.getId())
                .userId(order.getUserId())
                .totalPrice(order.getTotalPrice())
                .items(order.getItems())
                .orderNumber(order.getOrderNumber())
                .status(order.getStatus())
                .createdAt(order.getCreatedAt())
                .paymentMethod(paymentMethod)
                .address(order.getAddress())
                .customer(user.getFullName())
                .phoneNumber(order.getPhoneNumber())
                .emailCustomer(user.getEmail())
                .build();
    }
}
