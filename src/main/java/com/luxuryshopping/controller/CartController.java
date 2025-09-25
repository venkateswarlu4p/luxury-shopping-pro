package com.luxuryshopping.controller;

import com.luxuryshopping.entity.Cart;
import com.luxuryshopping.entity.User;
import com.luxuryshopping.service.CartService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cart")
public class CartController {
    
    private final CartService cartService;
    
    public CartController(CartService cartService) {
        this.cartService = cartService;
    }
    
    @GetMapping
    public String viewCart(Authentication authentication, Model model) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }
        
        User user = (User) authentication.getPrincipal();
        Cart cart = cartService.getOrCreateCart(user);
        model.addAttribute("cart", cart);
        
        return "cart";
    }
    
    @PostMapping("/add")
    @ResponseBody
    public String addToCart(
            @RequestParam Long productId,
            @RequestParam(defaultValue = "1") Integer quantity,
            Authentication authentication) {
        
        if (authentication == null || !authentication.isAuthenticated()) {
            return "error:User not authenticated";
        }
        
        try {
            User user = (User) authentication.getPrincipal();
            cartService.addToCart(user, productId, quantity);
            return "success:Product added to cart";
        } catch (Exception e) {
            return "error:" + e.getMessage();
        }
    }
    
    @PostMapping("/update")
    @ResponseBody
    public String updateCartItem(
            @RequestParam Long productId,
            @RequestParam Integer quantity,
            Authentication authentication) {
        
        if (authentication == null || !authentication.isAuthenticated()) {
            return "error:User not authenticated";
        }
        
        try {
            User user = (User) authentication.getPrincipal();
            cartService.updateCartItem(user, productId, quantity);
            return "success:Cart updated";
        } catch (Exception e) {
            return "error:" + e.getMessage();
        }
    }
    
    @PostMapping("/remove")
    @ResponseBody
    public String removeFromCart(
            @RequestParam Long productId,
            Authentication authentication) {
        
        if (authentication == null || !authentication.isAuthenticated()) {
            return "error:User not authenticated";
        }
        
        try {
            User user = (User) authentication.getPrincipal();
            cartService.removeFromCart(user, productId);
            return "success:Product removed from cart";
        } catch (Exception e) {
            return "error:" + e.getMessage();
        }
    }
    
    @PostMapping("/clear")
    @ResponseBody
    public String clearCart(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "error:User not authenticated";
        }
        
        try {
            User user = (User) authentication.getPrincipal();
            cartService.clearCart(user);
            return "success:Cart cleared";
        } catch (Exception e) {
            return "error:" + e.getMessage();
        }
    }
    
    @GetMapping("/count")
    @ResponseBody
    public String getCartItemCount(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "0";
        }
        
        User user = (User) authentication.getPrincipal();
        int count = cartService.getCartItemCount(user);
        return String.valueOf(count);
    }
}
