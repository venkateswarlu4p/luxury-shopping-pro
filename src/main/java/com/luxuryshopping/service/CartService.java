package com.luxuryshopping.service;

import com.luxuryshopping.entity.*;
import com.luxuryshopping.repository.CartRepository;
import com.luxuryshopping.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Optional;

@Service
@Transactional
public class CartService {
    
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    
    public CartService(CartRepository cartRepository, ProductRepository productRepository) {
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
    }
    
    public Cart getOrCreateCart(User user) {
        Optional<Cart> existingCart = cartRepository.findByUser(user);
        if (existingCart.isPresent()) {
            return existingCart.get();
        }
        
        Cart newCart = new Cart();
        newCart.setUser(user);
        newCart.setTotalAmount(BigDecimal.ZERO);
        newCart.setItemCount(0);
        return cartRepository.save(newCart);
    }
    
    public Cart addToCart(User user, Long productId, Integer quantity) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        
        if (product.getStockQuantity() < quantity) {
            throw new RuntimeException("Insufficient stock");
        }
        
        Cart cart = getOrCreateCart(user);
        
        // Check if product already exists in cart
        Optional<CartItem> existingItem = cart.getCartItems().stream()
                .filter(item -> item.getProduct().getId().equals(productId))
                .findFirst();
        
        if (existingItem.isPresent()) {
            CartItem item = existingItem.get();
            item.setQuantity(item.getQuantity() + quantity);
            item.calculateSubtotal();
        } else {
            CartItem newItem = new CartItem();
            newItem.setCart(cart);
            newItem.setProduct(product);
            newItem.setQuantity(quantity);
            newItem.setUnitPrice(product.getPrice());
            newItem.calculateSubtotal();
            cart.getCartItems().add(newItem);
        }
        
        cart.calculateTotals();
        return cartRepository.save(cart);
    }
    
    public Cart updateCartItem(User user, Long productId, Integer quantity) {
        Cart cart = getOrCreateCart(user);
        
        CartItem item = cart.getCartItems().stream()
                .filter(cartItem -> cartItem.getProduct().getId().equals(productId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Item not found in cart"));
        
        if (quantity <= 0) {
            cart.getCartItems().remove(item);
        } else {
            if (item.getProduct().getStockQuantity() < quantity) {
                throw new RuntimeException("Insufficient stock");
            }
            item.setQuantity(quantity);
            item.calculateSubtotal();
        }
        
        cart.calculateTotals();
        return cartRepository.save(cart);
    }
    
    public Cart removeFromCart(User user, Long productId) {
        Cart cart = getOrCreateCart(user);
        
        cart.getCartItems().removeIf(item -> item.getProduct().getId().equals(productId));
        cart.calculateTotals();
        
        return cartRepository.save(cart);
    }
    
    public Cart clearCart(User user) {
        Cart cart = getOrCreateCart(user);
        cart.getCartItems().clear();
        cart.calculateTotals();
        return cartRepository.save(cart);
    }
    
    public Optional<Cart> getCartByUser(User user) {
        return cartRepository.findByUser(user);
    }
    
    public int getCartItemCount(User user) {
        return getCartByUser(user)
                .map(Cart::getItemCount)
                .orElse(0);
    }
    
    public BigDecimal getCartTotal(User user) {
        return getCartByUser(user)
                .map(Cart::getTotalAmount)
                .orElse(BigDecimal.ZERO);
    }
}
