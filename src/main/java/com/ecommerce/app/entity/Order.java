package com.ecommerce.app.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
public class Order extends BaseEntity {

    @Column(name = "order_number", nullable = false, unique = true)
    private String orderNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status = OrderStatus.PENDING;

    @Column(name = "total_amount", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalAmount;

    @Column(name = "shipping_amount", precision = 10, scale = 2)
    private BigDecimal shippingAmount = BigDecimal.ZERO;

    @Column(name = "discount_amount", precision = 10, scale = 2)
    private BigDecimal discountAmount = BigDecimal.ZERO;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "shipping_address_id")
    private Address shippingAddress;

    @Column(name = "payment_method", length = 50)
    private String paymentMethod;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_status", length = 50)
    private PaymentStatus paymentStatus = PaymentStatus.PENDING;

    @Column(length = 500)
    private String notes;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> orderItems = new ArrayList<>();

    public enum OrderStatus {
        PENDING, CONFIRMED, PROCESSING, SHIPPED, DELIVERED, CANCELLED, REFUNDED
    }

    public enum PaymentStatus {
        PENDING, PAID, FAILED, REFUNDED
    }

    public Order() {}

    public static OrderBuilder builder() { return new OrderBuilder(); }

    public static class OrderBuilder {
        private String orderNumber, paymentMethod, notes;
        private User user; private Address shippingAddress;
        private OrderStatus status = OrderStatus.PENDING;
        private PaymentStatus paymentStatus = PaymentStatus.PENDING;
        private BigDecimal totalAmount, shippingAmount = BigDecimal.ZERO, discountAmount = BigDecimal.ZERO;
        private List<OrderItem> orderItems = new ArrayList<>();

        public OrderBuilder orderNumber(String v) { this.orderNumber = v; return this; }
        public OrderBuilder user(User v) { this.user = v; return this; }
        public OrderBuilder status(OrderStatus v) { this.status = v; return this; }
        public OrderBuilder paymentStatus(PaymentStatus v) { this.paymentStatus = v; return this; }
        public OrderBuilder totalAmount(BigDecimal v) { this.totalAmount = v; return this; }
        public OrderBuilder shippingAmount(BigDecimal v) { this.shippingAmount = v; return this; }
        public OrderBuilder discountAmount(BigDecimal v) { this.discountAmount = v; return this; }
        public OrderBuilder shippingAddress(Address v) { this.shippingAddress = v; return this; }
        public OrderBuilder paymentMethod(String v) { this.paymentMethod = v; return this; }
        public OrderBuilder notes(String v) { this.notes = v; return this; }
        public OrderBuilder orderItems(List<OrderItem> v) { this.orderItems = v; return this; }

        public Order build() {
            Order o = new Order();
            o.orderNumber = orderNumber; o.user = user; o.status = status;
            o.paymentStatus = paymentStatus; o.totalAmount = totalAmount;
            o.shippingAmount = shippingAmount; o.discountAmount = discountAmount;
            o.shippingAddress = shippingAddress; o.paymentMethod = paymentMethod;
            o.notes = notes; o.orderItems = orderItems;
            return o;
        }
    }

    public String getOrderNumber() { return orderNumber; }
    public void setOrderNumber(String v) { this.orderNumber = v; }
    public User getUser() { return user; }
    public void setUser(User v) { this.user = v; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus v) { this.status = v; }
    public PaymentStatus getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(PaymentStatus v) { this.paymentStatus = v; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal v) { this.totalAmount = v; }
    public BigDecimal getShippingAmount() { return shippingAmount; }
    public void setShippingAmount(BigDecimal v) { this.shippingAmount = v; }
    public BigDecimal getDiscountAmount() { return discountAmount; }
    public void setDiscountAmount(BigDecimal v) { this.discountAmount = v; }
    public Address getShippingAddress() { return shippingAddress; }
    public void setShippingAddress(Address v) { this.shippingAddress = v; }
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String v) { this.paymentMethod = v; }
    public String getNotes() { return notes; }
    public void setNotes(String v) { this.notes = v; }
    public List<OrderItem> getOrderItems() { return orderItems; }
    public void setOrderItems(List<OrderItem> v) { this.orderItems = v; }
}
