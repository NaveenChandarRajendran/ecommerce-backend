package com.ecommerce.app.dto.response;

import com.ecommerce.app.entity.Order;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class OrderResponse {
    private Long id; private String orderNumber;
    private Order.OrderStatus status; private Order.PaymentStatus paymentStatus;
    private BigDecimal totalAmount; private BigDecimal shippingAmount; private BigDecimal discountAmount;
    private String paymentMethod; private String notes;
    private AddressResponse shippingAddress; private List<OrderItemResponse> orderItems;
    private LocalDateTime createdAt; private LocalDateTime updatedAt;

    public OrderResponse() {}

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private Long id; private String orderNumber;
        private Order.OrderStatus status; private Order.PaymentStatus paymentStatus;
        private BigDecimal totalAmount; private BigDecimal shippingAmount; private BigDecimal discountAmount;
        private String paymentMethod; private String notes;
        private AddressResponse shippingAddress; private List<OrderItemResponse> orderItems;
        private LocalDateTime createdAt; private LocalDateTime updatedAt;

        public Builder id(Long v) { this.id = v; return this; }
        public Builder orderNumber(String v) { this.orderNumber = v; return this; }
        public Builder status(Order.OrderStatus v) { this.status = v; return this; }
        public Builder paymentStatus(Order.PaymentStatus v) { this.paymentStatus = v; return this; }
        public Builder totalAmount(BigDecimal v) { this.totalAmount = v; return this; }
        public Builder shippingAmount(BigDecimal v) { this.shippingAmount = v; return this; }
        public Builder discountAmount(BigDecimal v) { this.discountAmount = v; return this; }
        public Builder paymentMethod(String v) { this.paymentMethod = v; return this; }
        public Builder notes(String v) { this.notes = v; return this; }
        public Builder shippingAddress(AddressResponse v) { this.shippingAddress = v; return this; }
        public Builder orderItems(List<OrderItemResponse> v) { this.orderItems = v; return this; }
        public Builder createdAt(LocalDateTime v) { this.createdAt = v; return this; }
        public Builder updatedAt(LocalDateTime v) { this.updatedAt = v; return this; }
        public OrderResponse build() {
            OrderResponse r = new OrderResponse();
            r.id = id; r.orderNumber = orderNumber; r.status = status; r.paymentStatus = paymentStatus;
            r.totalAmount = totalAmount; r.shippingAmount = shippingAmount; r.discountAmount = discountAmount;
            r.paymentMethod = paymentMethod; r.notes = notes; r.shippingAddress = shippingAddress;
            r.orderItems = orderItems; r.createdAt = createdAt; r.updatedAt = updatedAt; return r;
        }
    }

    public Long getId() { return id; } public void setId(Long v) { this.id = v; }
    public String getOrderNumber() { return orderNumber; } public void setOrderNumber(String v) { this.orderNumber = v; }
    public Order.OrderStatus getStatus() { return status; } public void setStatus(Order.OrderStatus v) { this.status = v; }
    public Order.PaymentStatus getPaymentStatus() { return paymentStatus; } public void setPaymentStatus(Order.PaymentStatus v) { this.paymentStatus = v; }
    public BigDecimal getTotalAmount() { return totalAmount; } public void setTotalAmount(BigDecimal v) { this.totalAmount = v; }
    public BigDecimal getShippingAmount() { return shippingAmount; } public void setShippingAmount(BigDecimal v) { this.shippingAmount = v; }
    public BigDecimal getDiscountAmount() { return discountAmount; } public void setDiscountAmount(BigDecimal v) { this.discountAmount = v; }
    public String getPaymentMethod() { return paymentMethod; } public void setPaymentMethod(String v) { this.paymentMethod = v; }
    public String getNotes() { return notes; } public void setNotes(String v) { this.notes = v; }
    public AddressResponse getShippingAddress() { return shippingAddress; } public void setShippingAddress(AddressResponse v) { this.shippingAddress = v; }
    public List<OrderItemResponse> getOrderItems() { return orderItems; } public void setOrderItems(List<OrderItemResponse> v) { this.orderItems = v; }
    public LocalDateTime getCreatedAt() { return createdAt; } public void setCreatedAt(LocalDateTime v) { this.createdAt = v; }
    public LocalDateTime getUpdatedAt() { return updatedAt; } public void setUpdatedAt(LocalDateTime v) { this.updatedAt = v; }
}
