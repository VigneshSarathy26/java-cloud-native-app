package com.ecommerce.inventory.messaging;

import com.ecommerce.inventory.InventoryApplication;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.UUID;

@Component
@RequiredArgsConstructor
@Slf4j
public class OrderEventListener {

    private final InventoryApplication inventoryApplication;

    @RabbitListener(queues = "inventory-queue")
    public void handleOrderPlaced(Map<String, Object> orderEvent) {
        log.info("Received order event: {}", orderEvent);
        
        // Example: Reduce stock based on items in the event
        // (In a real app, you'd parse this properly and update a database)
        log.info("Processing stock reduction for Order ID: {}", orderEvent.get("id"));
    }
}
