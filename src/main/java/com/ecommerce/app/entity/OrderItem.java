package com.ecommerce.app.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "order_items")
public class OrderItem extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(nullable = false)
    private Integer quantity;

    @Column(name = "unit_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal unitPrice;

    @Column(name = "total_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalPrice;

    public OrderItem() {}

    public static OrderItemBuilder builder() { return new OrderItemBuilder(); }

    public static class OrderItemBuilder {
        private Order order; private Product product;
        private Integer quantity; private BigDecimal unitPrice; private BigDecimal totalPrice;

        public OrderItemBuilder order(Order v) { this.order = v; return this; }
        public OrderItemBuilder product(Product v) { this.product = v; return this; }
        public OrderItemBuilder quantity(Integer v) { this.quantity = v; return this; }
        public OrderItemBuilder unitPrice(BigDecimal v) { this.unitPrice = v; return this; }
        public OrderItemBuilder totalPrice(BigDecimal v) { this.totalPrice = v; return this; }

        public OrderItem build() {
            OrderItem oi = new OrderItem();
            oi.order = order; oi.product = product; oi.quantity = quantity;
            oi.unitPrice = unitPrice; oi.totalPrice = totalPrice;
            return oi;
        }
    }

    public Order getOrder() { return order; }
    public void setOrder(Order v) { this.order = v; }
    public Product getProduct() { return product; }
    public void setProduct(Product v) { this.product = v; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer v) { this.quantity = v; }
    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal v) { this.unitPrice = v; }
    public BigDecimal getTotalPrice() { return totalPrice; }
    public void setTotalPrice(BigDecimal v) { this.totalPrice = v; }
}
