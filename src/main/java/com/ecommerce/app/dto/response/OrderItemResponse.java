package com.ecommerce.app.dto.response;

import java.math.BigDecimal;

public class OrderItemResponse {
    private Long id; private Long productId; private String productName;
    private String productImage; private Integer quantity;
    private BigDecimal unitPrice; private BigDecimal totalPrice;

    public OrderItemResponse() {}

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private Long id; private Long productId; private String productName;
        private String productImage; private Integer quantity;
        private BigDecimal unitPrice; private BigDecimal totalPrice;

        public Builder id(Long v) { this.id = v; return this; }
        public Builder productId(Long v) { this.productId = v; return this; }
        public Builder productName(String v) { this.productName = v; return this; }
        public Builder productImage(String v) { this.productImage = v; return this; }
        public Builder quantity(Integer v) { this.quantity = v; return this; }
        public Builder unitPrice(BigDecimal v) { this.unitPrice = v; return this; }
        public Builder totalPrice(BigDecimal v) { this.totalPrice = v; return this; }
        public OrderItemResponse build() {
            OrderItemResponse r = new OrderItemResponse();
            r.id = id; r.productId = productId; r.productName = productName;
            r.productImage = productImage; r.quantity = quantity;
            r.unitPrice = unitPrice; r.totalPrice = totalPrice; return r;
        }
    }

    public Long getId() { return id; } public void setId(Long v) { this.id = v; }
    public Long getProductId() { return productId; } public void setProductId(Long v) { this.productId = v; }
    public String getProductName() { return productName; } public void setProductName(String v) { this.productName = v; }
    public String getProductImage() { return productImage; } public void setProductImage(String v) { this.productImage = v; }
    public Integer getQuantity() { return quantity; } public void setQuantity(Integer v) { this.quantity = v; }
    public BigDecimal getUnitPrice() { return unitPrice; } public void setUnitPrice(BigDecimal v) { this.unitPrice = v; }
    public BigDecimal getTotalPrice() { return totalPrice; } public void setTotalPrice(BigDecimal v) { this.totalPrice = v; }
}
