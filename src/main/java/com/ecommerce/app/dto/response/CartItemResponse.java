package com.ecommerce.app.dto.response;

import java.math.BigDecimal;

public class CartItemResponse {
    private Long id; private Long productId; private String productName;
    private String productImage; private BigDecimal productPrice;
    private BigDecimal productSalePrice; private Integer quantity; private BigDecimal subtotal;

    public CartItemResponse() {}

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private Long id; private Long productId; private String productName;
        private String productImage; private BigDecimal productPrice;
        private BigDecimal productSalePrice; private Integer quantity; private BigDecimal subtotal;

        public Builder id(Long v) { this.id = v; return this; }
        public Builder productId(Long v) { this.productId = v; return this; }
        public Builder productName(String v) { this.productName = v; return this; }
        public Builder productImage(String v) { this.productImage = v; return this; }
        public Builder productPrice(BigDecimal v) { this.productPrice = v; return this; }
        public Builder productSalePrice(BigDecimal v) { this.productSalePrice = v; return this; }
        public Builder quantity(Integer v) { this.quantity = v; return this; }
        public Builder subtotal(BigDecimal v) { this.subtotal = v; return this; }
        public CartItemResponse build() {
            CartItemResponse r = new CartItemResponse();
            r.id = id; r.productId = productId; r.productName = productName;
            r.productImage = productImage; r.productPrice = productPrice;
            r.productSalePrice = productSalePrice; r.quantity = quantity; r.subtotal = subtotal;
            return r;
        }
    }

    public Long getId() { return id; } public void setId(Long v) { this.id = v; }
    public Long getProductId() { return productId; } public void setProductId(Long v) { this.productId = v; }
    public String getProductName() { return productName; } public void setProductName(String v) { this.productName = v; }
    public String getProductImage() { return productImage; } public void setProductImage(String v) { this.productImage = v; }
    public BigDecimal getProductPrice() { return productPrice; } public void setProductPrice(BigDecimal v) { this.productPrice = v; }
    public BigDecimal getProductSalePrice() { return productSalePrice; } public void setProductSalePrice(BigDecimal v) { this.productSalePrice = v; }
    public Integer getQuantity() { return quantity; } public void setQuantity(Integer v) { this.quantity = v; }
    public BigDecimal getSubtotal() { return subtotal; } public void setSubtotal(BigDecimal v) { this.subtotal = v; }
}
