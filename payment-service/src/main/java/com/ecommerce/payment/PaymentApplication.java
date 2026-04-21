package com.ecommerce.payment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@SpringBootApplication
@RestController
@RequestMapping("/api/v1/payments")
public class PaymentApplication {

    public static void main(String[] args) {
        SpringApplication.run(PaymentApplication.class, args);
    }

    @PostMapping("/process")
    public String processPayment(@RequestParam UUID orderId, @RequestParam double amount) {
        // Mock payment processing
        return "Payment of " + amount + " for Order " + orderId + " successful!";
    }
}
