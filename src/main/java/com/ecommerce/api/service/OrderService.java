package com.ecommerce.api.service;

import com.ecommerce.api.dto.OrderRequest;
import com.ecommerce.api.dto.OrderResponse;
import com.ecommerce.api.exception.ResourceNotFoundException;
import com.ecommerce.api.mapper.OrderMapper;
import com.ecommerce.api.model.Order;
import com.ecommerce.api.model.Product;
import com.ecommerce.api.repository.OrderRepository;
import com.ecommerce.api.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final OrderRepository orderRepository;
    private final RabbitTemplate rabbitTemplate;
    private final ProductRepository productRepository;
    private final OrderMapper orderMapper;
    
    private final String ORDER_EXCHANGE = "order-exchange";
    private final String ORDER_ROUTING_KEY = "order-placed";

    @Transactional
    public OrderResponse createOrder(OrderRequest request) {
        log.info("Creating order for customer: {}", request.customerId());
        
        List<Order.OrderItem> orderItems = request.items().stream()
                .map(item -> {
                    Product product = productRepository.findById(item.productId())
                            .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + item.productId()));
                    
                    if (product.getStockQuantity() < item.quantity()) {
                        throw new RuntimeException("Insufficient stock for product: " + product.getName());
                    }
                    
                    // Deduct stock
                    product.setStockQuantity(product.getStockQuantity() - item.quantity());
                    productRepository.save(product);
                    
                    return Order.OrderItem.builder()
                            .productId(product.getId())
                            .productName(product.getName())
                            .quantity(item.quantity())
                            .price(product.getPrice())
                            .build();
                })
                .toList();

        BigDecimal totalAmount = orderItems.stream()
                .map(item -> item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Order order = Order.builder()
                .customerId(request.customerId())
                .items(orderItems)
                .totalAmount(totalAmount)
                .status("CREATED")
                .build();

        Order savedOrder = orderRepository.save(order);
        
        log.info("Sending order-placed event for order: {}", savedOrder.getId());
        rabbitTemplate.convertAndSend(ORDER_EXCHANGE, ORDER_ROUTING_KEY, savedOrder);
        
        return orderMapper.toResponse(savedOrder);
    }

    public List<OrderResponse> getOrdersByCustomerId(UUID customerId) {
        return orderRepository.findByCustomerId(customerId).stream()
                .map(orderMapper::toResponse)
                .toList();
    }
}
