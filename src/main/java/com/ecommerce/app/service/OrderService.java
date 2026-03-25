package com.ecommerce.app.service;

import com.ecommerce.app.dto.request.OrderRequest;
import com.ecommerce.app.dto.response.OrderResponse;
import com.ecommerce.app.dto.response.PageResponse;
import com.ecommerce.app.entity.Order;
import org.springframework.data.domain.Pageable;

public interface OrderService {
    OrderResponse createOrder(Long userId, OrderRequest request);
    OrderResponse getOrderById(Long orderId, Long userId);
    OrderResponse getOrderByOrderNumber(String orderNumber);
    PageResponse<OrderResponse> getOrdersByUser(Long userId, Pageable pageable);
    PageResponse<OrderResponse> getAllOrders(Pageable pageable);
    OrderResponse updateOrderStatus(Long orderId, Order.OrderStatus status);
    void cancelOrder(Long orderId, Long userId);
}
