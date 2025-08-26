package com.ecommerce.E_commerce.repository;

import com.ecommerce.E_commerce.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    @Transactional
    void deleteByProductId(Long productId);
}
