package com.ecommerce.app.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "cart_items")
public class CartItem extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cart_id", nullable = false)
    private Cart cart;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(nullable = false)
    private Integer quantity = 1;

    public CartItem() {}

    public static CartItemBuilder builder() { return new CartItemBuilder(); }

    public static class CartItemBuilder {
        private Cart cart;
        private Product product;
        private Integer quantity = 1;

        public CartItemBuilder cart(Cart v) { this.cart = v; return this; }
        public CartItemBuilder product(Product v) { this.product = v; return this; }
        public CartItemBuilder quantity(Integer v) { this.quantity = v; return this; }

        public CartItem build() {
            CartItem ci = new CartItem();
            ci.cart = cart; ci.product = product; ci.quantity = quantity;
            return ci;
        }
    }

    public Cart getCart() { return cart; }
    public void setCart(Cart v) { this.cart = v; }
    public Product getProduct() { return product; }
    public void setProduct(Product v) { this.product = v; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer v) { this.quantity = v; }
}
