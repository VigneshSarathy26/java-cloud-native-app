package com.ecommerce.inventory;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@SpringBootApplication
@RestController
@RequestMapping("/api/v1/inventory")
public class InventoryApplication {

    private final Map<UUID, Integer> stock = new HashMap<>();

    public static void main(String[] args) {
        SpringApplication.run(InventoryApplication.class, args);
    }

    @GetMapping("/{productId}")
    public int getStock(@PathVariable UUID productId) {
        return stock.getOrDefault(productId, 0);
    }

    @PostMapping("/{productId}/add")
    public int addStock(@PathVariable UUID productId, @RequestParam int amount) {
        stock.put(productId, stock.getOrDefault(productId, 0) + amount);
        return stock.get(productId);
    }
}
