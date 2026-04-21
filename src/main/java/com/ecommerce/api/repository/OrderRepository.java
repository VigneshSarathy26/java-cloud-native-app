package com.ecommerce.api.repository;

import com.ecommerce.api.model.Order;
import java.util.List;
import java.util.UUID;

public interface OrderRepository {
    Order save(Order order);
    Order findById(String id);
    List<Order> findByCustomerId(UUID customerId);
}
