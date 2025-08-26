package com.ecommerce.E_commerce.controller;

import com.ecommerce.E_commerce.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PaymentController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/payment/confirm/{orderId}")
    public String confirmPayment(@PathVariable Long orderId) {
        // Mark the order as completed
        orderService.markOrderAsCompleted(orderId);
        // Redirect to success page
        return "redirect:/order/success/" + orderId;
    }
}
