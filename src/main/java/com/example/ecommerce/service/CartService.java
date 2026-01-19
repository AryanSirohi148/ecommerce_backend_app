package com.example.ecommerce.service;

import com.example.ecommerce.model.CartItem;
import com.example.ecommerce.model.Product;
import com.example.ecommerce.repository.CartRepository;
import com.example.ecommerce.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private ProductRepository productRepository;

    public CartItem addToCart(String userId, String productId, Integer quantity) {
        // Simple check if product exists
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (product.getStock() < quantity) {
            throw new RuntimeException("Insufficient stock");
        }

        // Logic to update existing cart item could be added here,
        // for simplicity we are adding a new item or updating if we did a search.
        // Assuming assignment implies simple add, but let's do a basic check.
        // Since Mongo doesn't enforce schema, let's keep it simple as per spec.

        CartItem cartItem = new CartItem();
        cartItem.setUserId(userId);
        cartItem.setProductId(productId);
        cartItem.setQuantity(quantity);
        return cartRepository.save(cartItem);
    }

    public List<Map<String, Object>> getCartItems(String userId) {
        List<CartItem> items = cartRepository.findByUserId(userId);
        return items.stream().map(item -> {
            Product product = productRepository.findById(item.getProductId()).orElse(null);
            return Map.of(
                    "id", item.getId(),
                    "productId", item.getProductId(),
                    "quantity", item.getQuantity(),
                    "product", product != null ? product : "Product not found");
        }).collect(Collectors.toList());
    }

    @Transactional
    public void clearCart(String userId) {
        cartRepository.deleteByUserId(userId);
    }
}
