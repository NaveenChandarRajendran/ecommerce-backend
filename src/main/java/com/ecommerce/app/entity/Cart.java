package com.ecommerce.app.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "carts")
public class Cart extends BaseEntity {

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CartItem> cartItems = new ArrayList<>();

    public Cart() {}

    public static CartBuilder builder() { return new CartBuilder(); }

    public static class CartBuilder {
        private User user;
        private List<CartItem> cartItems = new ArrayList<>();

        public CartBuilder user(User v) { this.user = v; return this; }
        public CartBuilder cartItems(List<CartItem> v) { this.cartItems = v; return this; }

        public Cart build() {
            Cart c = new Cart();
            c.user = user; c.cartItems = cartItems;
            return c;
        }
    }

    public BigDecimal getTotalAmount() {
        return cartItems.stream()
                .map(item -> item.getProduct().getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public User getUser() { return user; }
    public void setUser(User v) { this.user = v; }
    public List<CartItem> getCartItems() { return cartItems; }
    public void setCartItems(List<CartItem> v) { this.cartItems = v; }
}
