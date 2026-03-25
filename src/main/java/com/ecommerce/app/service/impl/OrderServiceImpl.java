package com.ecommerce.app.service.impl;

import com.ecommerce.app.dto.request.OrderRequest;
import com.ecommerce.app.dto.response.OrderResponse;
import com.ecommerce.app.dto.response.PageResponse;
import com.ecommerce.app.entity.*;
import com.ecommerce.app.exception.BadRequestException;
import com.ecommerce.app.exception.ResourceNotFoundException;
import com.ecommerce.app.mapper.OrderMapper;
import com.ecommerce.app.repository.*;
import com.ecommerce.app.service.CartService;
import com.ecommerce.app.service.OrderService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final UserRepository userRepository;
    private final AddressRepository addressRepository;
    private final ProductRepository productRepository;
    private final OrderMapper orderMapper;
    private final CartService cartService;

    public OrderServiceImpl(OrderRepository orderRepository, CartRepository cartRepository,
                            UserRepository userRepository, AddressRepository addressRepository,
                            ProductRepository productRepository, OrderMapper orderMapper,
                            CartService cartService) {
        this.orderRepository = orderRepository;
        this.cartRepository = cartRepository;
        this.userRepository = userRepository;
        this.addressRepository = addressRepository;
        this.productRepository = productRepository;
        this.orderMapper = orderMapper;
        this.cartService = cartService;
    }

    @Override
    public OrderResponse createOrder(Long userId, OrderRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart", "userId", userId));
        if (cart.getCartItems().isEmpty()) throw new BadRequestException("Cannot create order: cart is empty");

        Address shippingAddress = addressRepository.findById(request.getShippingAddressId())
                .orElseThrow(() -> new ResourceNotFoundException("Address", "id", request.getShippingAddressId()));

        Order order = Order.builder()
                .orderNumber(generateOrderNumber()).user(user).shippingAddress(shippingAddress)
                .paymentMethod(request.getPaymentMethod()).notes(request.getNotes())
                .status(Order.OrderStatus.PENDING).paymentStatus(Order.PaymentStatus.PENDING)
                .shippingAmount(BigDecimal.valueOf(5.99)).discountAmount(BigDecimal.ZERO).build();

        List<OrderItem> orderItems = cart.getCartItems().stream().map(cartItem -> {
            Product product = cartItem.getProduct();
            if (product.getStock() < cartItem.getQuantity())
                throw new BadRequestException("Insufficient stock for product: " + product.getName());
            BigDecimal unitPrice = product.getSalePrice() != null ? product.getSalePrice() : product.getPrice();
            product.setStock(product.getStock() - cartItem.getQuantity());
            productRepository.save(product);
            return OrderItem.builder().order(order).product(product).quantity(cartItem.getQuantity())
                    .unitPrice(unitPrice).totalPrice(unitPrice.multiply(BigDecimal.valueOf(cartItem.getQuantity()))).build();
        }).collect(Collectors.toList());

        order.setOrderItems(orderItems);
        BigDecimal subtotal = orderItems.stream().map(OrderItem::getTotalPrice).reduce(BigDecimal.ZERO, BigDecimal::add);
        order.setTotalAmount(subtotal.add(order.getShippingAmount()).subtract(order.getDiscountAmount()));

        Order savedOrder = orderRepository.save(order);
        cartService.clearCart(userId);
        return orderMapper.toResponse(savedOrder);
    }

    @Override
    @Transactional(readOnly = true)
    public OrderResponse getOrderById(Long orderId, Long userId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "id", orderId));
        if (!order.getUser().getId().equals(userId)) throw new BadRequestException("Order does not belong to user");
        return orderMapper.toResponse(order);
    }

    @Override
    @Transactional(readOnly = true)
    public OrderResponse getOrderByOrderNumber(String orderNumber) {
        return orderMapper.toResponse(orderRepository.findByOrderNumber(orderNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "orderNumber", orderNumber)));
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<OrderResponse> getOrdersByUser(Long userId, Pageable pageable) {
        return toPageResponse(orderRepository.findByUserId(userId, pageable));
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<OrderResponse> getAllOrders(Pageable pageable) {
        return toPageResponse(orderRepository.findAll(pageable));
    }

    @Override
    public OrderResponse updateOrderStatus(Long orderId, Order.OrderStatus status) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "id", orderId));
        order.setStatus(status);
        return orderMapper.toResponse(orderRepository.save(order));
    }

    @Override
    public void cancelOrder(Long orderId, Long userId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "id", orderId));
        if (!order.getUser().getId().equals(userId)) throw new BadRequestException("Order does not belong to user");
        if (order.getStatus() == Order.OrderStatus.SHIPPED || order.getStatus() == Order.OrderStatus.DELIVERED)
            throw new BadRequestException("Cannot cancel order in status: " + order.getStatus());
        order.getOrderItems().forEach(item -> {
            Product product = item.getProduct();
            product.setStock(product.getStock() + item.getQuantity());
            productRepository.save(product);
        });
        order.setStatus(Order.OrderStatus.CANCELLED);
        orderRepository.save(order);
    }

    private String generateOrderNumber() {
        return "ORD-" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"))
                + "-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
    }

    private PageResponse<OrderResponse> toPageResponse(Page<Order> page) {
        List<OrderResponse> content = page.getContent().stream()
                .map(orderMapper::toResponse).collect(Collectors.toList());
        return PageResponse.<OrderResponse>builder().content(content).pageNumber(page.getNumber())
                .pageSize(page.getSize()).totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages()).last(page.isLast()).first(page.isFirst()).build();
    }
}
