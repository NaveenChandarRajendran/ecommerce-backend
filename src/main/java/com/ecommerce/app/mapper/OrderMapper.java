package com.ecommerce.app.mapper;

import com.ecommerce.app.dto.response.OrderItemResponse;
import com.ecommerce.app.dto.response.OrderResponse;
import com.ecommerce.app.entity.Order;
import com.ecommerce.app.entity.OrderItem;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class OrderMapper {

    private final AddressMapper addressMapper;

    public OrderMapper(AddressMapper addressMapper) {
        this.addressMapper = addressMapper;
    }

    public OrderResponse toResponse(Order order) {
        if (order == null) return null;
        OrderResponse r = new OrderResponse();
        r.setId(order.getId());
        r.setOrderNumber(order.getOrderNumber());
        r.setStatus(order.getStatus());
        r.setPaymentStatus(order.getPaymentStatus());
        r.setTotalAmount(order.getTotalAmount());
        r.setShippingAmount(order.getShippingAmount());
        r.setDiscountAmount(order.getDiscountAmount());
        r.setPaymentMethod(order.getPaymentMethod());
        r.setNotes(order.getNotes());
        r.setCreatedAt(order.getCreatedAt());
        r.setUpdatedAt(order.getUpdatedAt());
        r.setShippingAddress(addressMapper.toResponse(order.getShippingAddress()));
        if (order.getOrderItems() != null) {
            r.setOrderItems(order.getOrderItems().stream()
                    .map(this::toItemResponse)
                    .collect(Collectors.toList()));
        }
        return r;
    }

    public OrderItemResponse toItemResponse(OrderItem item) {
        if (item == null) return null;
        OrderItemResponse r = new OrderItemResponse();
        r.setId(item.getId());
        r.setProductId(item.getProduct().getId());
        r.setProductName(item.getProduct().getName());
        r.setProductImage(item.getProduct().getImageUrl());
        r.setQuantity(item.getQuantity());
        r.setUnitPrice(item.getUnitPrice());
        r.setTotalPrice(item.getTotalPrice());
        return r;
    }
}
