package com.ecommerce.E_commerce.service;

import com.ecommerce.E_commerce.entity.*;
import com.ecommerce.E_commerce.repository.CartRepository;
import com.ecommerce.E_commerce.repository.OrderRepository;
import com.ecommerce.E_commerce.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private ProductRepository productRepository;

    // ================= Create Order from Cart =================
    @Transactional
    public Order createOrderFromCart(User user) {
        Cart cart = cartRepository.findByUser(user).orElse(null);

        if (cart == null || cart.getItems().isEmpty()) {
            throw new IllegalStateException("Cannot create an order from an empty cart.");
        }

        Order order = new Order();
        order.setUser(user);
        order.setOrderDate(LocalDateTime.now());
        order.setStatus("PENDING_PAYMENT");

        BigDecimal totalAmount = BigDecimal.ZERO;
        for (CartItem cartItem : cart.getItems()) {
            Product product = cartItem.getProduct();
            int quantity = cartItem.getQuantity();

            // Check stock
            if (product.getQuantity() < quantity) {
                throw new IllegalArgumentException("Not enough stock for product: " + product.getName());
            }

            OrderItem orderItem = new OrderItem();
            orderItem.setProduct(product);
            orderItem.setQuantity(quantity);
            orderItem.setPriceAtOrder(product.getPrice());
            order.addOrderItem(orderItem);

            totalAmount = totalAmount.add(product.getPrice().multiply(BigDecimal.valueOf(quantity)));

            // Update stock
            product.setQuantity(product.getQuantity() - quantity);
            productRepository.save(product);
        }

        order.setTotalAmount(totalAmount);
        orderRepository.save(order);

        // Clear cart after placing the order
        cartRepository.delete(cart);

        return order;
    }

    // ================= Get Order by ID =================
    public Order getOrderById(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found with ID: " + orderId));
    }

    // ================= Mark Order as Completed =================
    @Transactional
    public void markOrderAsCompleted(Long orderId) {
        Order order = getOrderById(orderId);
        order.setStatus("COMPLETED");
        orderRepository.save(order);
    }

    // ================= Get Orders by User =================
    public List<Order> getOrdersByUser(User user) {
        return orderRepository.findByUser(user);
    }

    // ================= Save Delivery Address =================
    @Transactional
    public void saveDeliveryAddress(Long orderId, String address, String city, String postalCode, String phoneNumber) {
        Order order = getOrderById(orderId);
        order.setDeliveryAddress(address);
        order.setCity(city);
        order.setPostalCode(postalCode);
        order.setPhoneNumber(phoneNumber);
        orderRepository.save(order);
    }

    // ================= Get Latest Order for User =================
    public Order getLatestOrderForUser(User user) {
        List<Order> orders = orderRepository.findByUserOrderByOrderDateDesc(user);
        if (orders.isEmpty()) {
            throw new IllegalStateException("No orders found for this user.");
        }
        return orders.get(0);
    }
}
