package com.ecommerce.E_commerce.repository;

import com.ecommerce.E_commerce.entity.User;
import com.ecommerce.E_commerce.entity.Wishlist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface WishlistRepository extends JpaRepository<Wishlist, Long> {
    Optional<Wishlist> findByUser(User user);

    @Modifying
    @Transactional
    @Query(value = "DELETE FROM wishlist_product WHERE product_id = :productId", nativeQuery = true)
    void deleteByProductId(Long productId);
}
