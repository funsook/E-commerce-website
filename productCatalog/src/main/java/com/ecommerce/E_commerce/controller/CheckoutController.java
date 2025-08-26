package com.ecommerce.E_commerce.controller;

import com.ecommerce.E_commerce.entity.Address;
import com.ecommerce.E_commerce.entity.Order;
import com.ecommerce.E_commerce.entity.User;
import com.ecommerce.E_commerce.service.AddressService;
import com.ecommerce.E_commerce.service.OrderService;
import com.ecommerce.E_commerce.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/checkout")
public class CheckoutController {

    @Autowired
    private AddressService addressService;

    @Autowired
    private OrderService orderService;

    @Autowired
    private UserService userService;

    // Step 1: Show Address Form
    @GetMapping("/address")
    public String showAddressForm(Model model) {
        model.addAttribute("address", new Address());
        return "add-address";
    }

    // Step 2: Save Address and Redirect to Payment
    @PostMapping("/address")
    public String saveAddress(@ModelAttribute Address address, HttpSession session) {
        User user = userService.getCurrentUser();
        if (user == null) {
            return "redirect:/login";
        }

        address.setUserId(user.getId());
        Address savedAddress = addressService.saveAddress(address);
        session.setAttribute("userAddress", savedAddress);

        // Redirect to payment with latest order
        Order latestOrder = orderService.getLatestOrderForUser(user);
        session.setAttribute("latestOrder", latestOrder);

        return "redirect:/checkout/payment";
    }

    // Step 3: Show Payment Page
    @GetMapping("/payment")
    public String showPaymentPage(HttpSession session, Model model) {
        Address address = (Address) session.getAttribute("userAddress");
        Order order = (Order) session.getAttribute("latestOrder");

        if (address == null || order == null) {
            return "redirect:/cart/view";
        }

        model.addAttribute("address", address);
        model.addAttribute("order", order);
        return "payment";
    }
}
