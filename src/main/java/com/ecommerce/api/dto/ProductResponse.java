package com.ecommerce.api.dto;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

public record ProductResponse(
    UUID id,
    String name,
    String description,
    BigDecimal price,
    Integer stockQuantity,
    OffsetDateTime createdAt,
    OffsetDateTime updatedAt
) {}
