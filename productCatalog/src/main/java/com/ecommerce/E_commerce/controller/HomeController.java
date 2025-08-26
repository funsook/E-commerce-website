package com.ecommerce.E_commerce.controller;

import com.ecommerce.E_commerce.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class HomeController {

    @Autowired
    private ProductService productService;

    @GetMapping({"/", "/home"})
    public String home(Model model,
                       @RequestParam(name = "categoryId", required = false) Long categoryId,
                       @RequestParam(name = "keyword", required = false) String keyword,
                       HttpServletRequest request) {

        // Add CSRF token for forms
        CsrfToken csrfToken = (CsrfToken) request.getAttribute(CsrfToken.class.getName());
        model.addAttribute("_csrf", csrfToken);

        // Search products if keyword is present
        if (keyword != null && !keyword.isBlank()) {
            model.addAttribute("products", productService.searchProducts(keyword));
            model.addAttribute("keyword", keyword);
        }
        // Load products based on category
        else if (categoryId != null) {
            model.addAttribute("products", productService.getProductsByCategoryId(categoryId));
        }
        // Load all products
        else {
            model.addAttribute("products", productService.getAllProducts());
        }

        // Add categories for the sidebar
        model.addAttribute("categories", productService.getAllCategories());
        return "home";
    }
}
