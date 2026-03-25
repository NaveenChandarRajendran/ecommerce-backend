package com.ecommerce.app.service.impl;

import com.ecommerce.app.dto.request.CartItemRequest;
import com.ecommerce.app.dto.response.CartItemResponse;
import com.ecommerce.app.dto.response.CartResponse;
import com.ecommerce.app.entity.Cart;
import com.ecommerce.app.entity.CartItem;
import com.ecommerce.app.entity.Product;
import com.ecommerce.app.exception.BadRequestException;
import com.ecommerce.app.exception.ResourceNotFoundException;
import com.ecommerce.app.repository.CartRepository;
import com.ecommerce.app.repository.ProductRepository;
import com.ecommerce.app.service.CartService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;

    public CartServiceImpl(CartRepository cartRepository, ProductRepository productRepository) {
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public CartResponse getCartByUserId(Long userId) {
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart", "userId", userId));
        return toCartResponse(cart);
    }

    @Override
    public CartResponse addItemToCart(Long userId, CartItemRequest request) {
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart", "userId", userId));
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Product", "id", request.getProductId()));
        if (!product.isActive()) throw new BadRequestException("Product is not available: " + product.getName());
        if (product.getStock() < request.getQuantity()) throw new BadRequestException("Insufficient stock for product: " + product.getName());

        CartItem existingItem = cart.getCartItems().stream()
                .filter(item -> item.getProduct().getId().equals(request.getProductId()))
                .findFirst().orElse(null);
        if (existingItem != null) {
            int newQty = existingItem.getQuantity() + request.getQuantity();
            if (product.getStock() < newQty) throw new BadRequestException("Insufficient stock for requested quantity");
            existingItem.setQuantity(newQty);
        } else {
            cart.getCartItems().add(CartItem.builder().cart(cart).product(product).quantity(request.getQuantity()).build());
        }
        return toCartResponse(cartRepository.save(cart));
    }

    @Override
    public CartResponse updateCartItem(Long userId, Long cartItemId, Integer quantity) {
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart", "userId", userId));
        CartItem item = cart.getCartItems().stream().filter(ci -> ci.getId().equals(cartItemId))
                .findFirst().orElseThrow(() -> new ResourceNotFoundException("CartItem", "id", cartItemId));
        if (item.getProduct().getStock() < quantity) throw new BadRequestException("Insufficient stock");
        item.setQuantity(quantity);
        return toCartResponse(cartRepository.save(cart));
    }

    @Override
    public CartResponse removeItemFromCart(Long userId, Long cartItemId) {
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart", "userId", userId));
        cart.getCartItems().removeIf(item -> item.getId().equals(cartItemId));
        return toCartResponse(cartRepository.save(cart));
    }

    @Override
    public void clearCart(Long userId) {
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart", "userId", userId));
        cart.getCartItems().clear();
        cartRepository.save(cart);
    }

    private CartResponse toCartResponse(Cart cart) {
        List<CartItemResponse> itemResponses = cart.getCartItems().stream()
                .map(this::toCartItemResponse).collect(Collectors.toList());
        BigDecimal total = itemResponses.stream().map(CartItemResponse::getSubtotal).reduce(BigDecimal.ZERO, BigDecimal::add);
        return CartResponse.builder().id(cart.getId()).cartItems(itemResponses).totalAmount(total)
                .itemCount(itemResponses.stream().mapToInt(CartItemResponse::getQuantity).sum()).build();
    }

    private CartItemResponse toCartItemResponse(CartItem item) {
        Product p = item.getProduct();
        BigDecimal price = p.getSalePrice() != null ? p.getSalePrice() : p.getPrice();
        return CartItemResponse.builder().id(item.getId()).productId(p.getId())
                .productName(p.getName()).productImage(p.getImageUrl())
                .productPrice(p.getPrice()).productSalePrice(p.getSalePrice())
                .quantity(item.getQuantity()).subtotal(price.multiply(BigDecimal.valueOf(item.getQuantity()))).build();
    }
}
