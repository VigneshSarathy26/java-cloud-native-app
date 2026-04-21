package com.ecommerce.api.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record OrderResponse(
    String id,
    UUID customerId,
    List<OrderItemResponse> items,
    BigDecimal totalAmount,
    String status,
    Instant orderDate
) {
    public record OrderItemResponse(
        UUID productId,
        String productName,
        Integer quantity,
        BigDecimal price
    ) {}
}
