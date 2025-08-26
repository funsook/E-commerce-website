package com.ecommerce.E_commerce.repository;

import com.ecommerce.E_commerce.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {

    // Fetch all addresses by a user
    List<Address> findByUserId(Long userId);
}
