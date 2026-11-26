
package com.retail.payment_service;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class PaymentController {

    @GetMapping("/payment")
    public Map<String, String> payment() {
        return Map.of(
            "service", "Payment Service",
            "status", "Payment successful",
            "message", "Retail payment service is running"
        );
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of(
            "status", "UP"
        );
    }
}
