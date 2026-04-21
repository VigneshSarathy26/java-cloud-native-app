package com.ecommerce.api.mapper;

import com.ecommerce.api.dto.OrderResponse;
import com.ecommerce.api.model.Order;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    OrderResponse toResponse(Order order);
}
