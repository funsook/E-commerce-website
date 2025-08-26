package com.ecommerce.E_commerce.service;

import com.ecommerce.E_commerce.entity.Category;
import com.ecommerce.E_commerce.entity.Product;
import com.ecommerce.E_commerce.repository.CategoryRepository;
import com.ecommerce.E_commerce.repository.ProductRepository;
import com.ecommerce.E_commerce.repository.CartItemRepository;
import com.ecommerce.E_commerce.repository.WishlistRepository;
import com.ecommerce.E_commerce.repository.OrderItemRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private WishlistRepository wishlistRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    // Save a new product
    public void saveProduct(Product product) {
        productRepository.save(product);
    }

    // Get all products
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Get all categories
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    // Get category by ID
    public Category getCategoryById(Long id) {
        return categoryRepository.findById(id).orElse(null);
    }

    // Get product by ID
    public Product getProductById(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    // Delete product with all related references
    @Transactional
    public void deleteProduct(Long productId) {
        // Remove references in cart items
        cartItemRepository.deleteByProductId(productId);

        // Remove references in wishlist
        wishlistRepository.deleteByProductId(productId);

        // Remove references in order items
        orderItemRepository.deleteByProductId(productId);

        // Finally, delete the product
        productRepository.deleteById(productId);
    }

    // Update product stock
    @Transactional
    public void updateProductStock(Long productId, int newQuantity) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found with ID: " + productId));
        product.setQuantity(newQuantity);
        productRepository.save(product);
    }

    // Get products by category ID
    public List<Product> getProductsByCategoryId(Long categoryId) {
        return categoryRepository.findById(categoryId)
                .map(productRepository::findByCategory)
                .orElse(List.of());
    }

    // Search products by keyword (case-insensitive)
    public List<Product> searchProducts(String keyword) {
        return productRepository.findByNameContainingIgnoreCase(keyword);
    }
}
