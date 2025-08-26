package com.ecommerce.E_commerce.repository;

import com.ecommerce.E_commerce.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    @Transactional
    void deleteByProductId(Long productId);
}
