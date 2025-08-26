package com.ecommerce.E_commerce.repository;

import com.ecommerce.E_commerce.entity.Order;
import com.ecommerce.E_commerce.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByUser(User user);

    // This is required for getLatestOrderForUser() in OrderService
    List<Order> findByUserOrderByOrderDateDesc(User user);
}
