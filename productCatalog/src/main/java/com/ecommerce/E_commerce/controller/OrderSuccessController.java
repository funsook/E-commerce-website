package com.ecommerce.E_commerce.controller;

import com.ecommerce.E_commerce.entity.Order;
import com.ecommerce.E_commerce.service.OrderService;
import com.ecommerce.E_commerce.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class OrderSuccessController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private UserService userService;

    // Show order success page
    @GetMapping("/order/success/{orderId}")
    public String orderSuccess(@PathVariable Long orderId, Model model) {
        Order order = orderService.getOrderById(orderId);

        if (order == null) {
            model.addAttribute("errorMessage", "Order not found.");
            return "error";
        }

        model.addAttribute("order", order);
        return "order_success"; // Thymeleaf template
    }
}
