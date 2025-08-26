package com.ecommerce.E_commerce.controller;

import com.ecommerce.E_commerce.entity.Order;
import com.ecommerce.E_commerce.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    // Show address form
    @GetMapping("/address/{orderId}")
    public String showAddressForm(@PathVariable Long orderId, Model model) {
        Order order = orderService.getOrderById(orderId);
        model.addAttribute("order", order);
        return "address_form";
    }

    // Handle address form submission
    @PostMapping("/address/{orderId}")
    public String saveAddress(@PathVariable Long orderId,
                              @RequestParam("address") String address,
                              @RequestParam("city") String city,
                              @RequestParam("postalCode") String postalCode,
                              @RequestParam("phone") String phone) {

        orderService.saveDeliveryAddress(orderId, address, city, postalCode, phone);

        // After saving the address, go to payment page
        return "redirect:/payment/" + orderId;
    }
}
