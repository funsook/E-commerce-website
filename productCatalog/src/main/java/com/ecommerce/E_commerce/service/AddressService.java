package com.ecommerce.E_commerce.service;

import com.ecommerce.E_commerce.entity.Address;
import java.util.List;

public interface AddressService {
    Address saveAddress(Address address);
    List<Address> getAddressesByUserId(Long userId);
}
