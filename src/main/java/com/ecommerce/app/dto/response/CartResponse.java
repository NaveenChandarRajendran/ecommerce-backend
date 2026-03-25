package com.ecommerce.app.dto.response;

import java.math.BigDecimal;
import java.util.List;

public class CartResponse {
    private Long id;
    private List<CartItemResponse> cartItems;
    private BigDecimal totalAmount;
    private Integer itemCount;

    public CartResponse() {}

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private Long id; private List<CartItemResponse> cartItems;
        private BigDecimal totalAmount; private Integer itemCount;

        public Builder id(Long v) { this.id = v; return this; }
        public Builder cartItems(List<CartItemResponse> v) { this.cartItems = v; return this; }
        public Builder totalAmount(BigDecimal v) { this.totalAmount = v; return this; }
        public Builder itemCount(Integer v) { this.itemCount = v; return this; }
        public CartResponse build() {
            CartResponse r = new CartResponse();
            r.id = id; r.cartItems = cartItems; r.totalAmount = totalAmount; r.itemCount = itemCount;
            return r;
        }
    }

    public Long getId() { return id; } public void setId(Long v) { this.id = v; }
    public List<CartItemResponse> getCartItems() { return cartItems; } public void setCartItems(List<CartItemResponse> v) { this.cartItems = v; }
    public BigDecimal getTotalAmount() { return totalAmount; } public void setTotalAmount(BigDecimal v) { this.totalAmount = v; }
    public Integer getItemCount() { return itemCount; } public void setItemCount(Integer v) { this.itemCount = v; }
}
