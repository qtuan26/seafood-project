package com.qtuan.seafood.services;

import com.qtuan.seafood.dtos.requests.CreateOrderRequest;
import com.qtuan.seafood.dtos.responses.OrderResponse;
import com.qtuan.seafood.enums.OrderStatus;

import java.util.List;

public interface OrderService {
    public OrderResponse createOrder(CreateOrderRequest createOrderRequest);
    public List<OrderResponse> getMyOrders();
    public OrderResponse getOrderById(String orderId);

    public OrderResponse orderDetailForAdmin(String orderId);
    public OrderResponse cancelOrder(String orderId);

    public List<OrderResponse> getAllOrders();

    public OrderResponse updateOrderStatus(String orderId, OrderStatus status);
}
