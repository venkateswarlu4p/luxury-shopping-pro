package com.luxuryshopping.controller;

import com.luxuryshopping.entity.Product;
import com.luxuryshopping.service.ProductService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class HomeController {
    
    private final ProductService productService;
    
    public HomeController(ProductService productService) {
        this.productService = productService;
    }
    
    @GetMapping("/")
    public String home(Model model) {
        // Get featured products
        List<Product> featuredProducts = productService.getFeaturedProducts();
        model.addAttribute("featuredProducts", featuredProducts);
        
        // Get new arrivals
        List<Product> newArrivals = productService.getNewArrivals();
        model.addAttribute("newArrivals", newArrivals);
        
        // Get products on sale
        List<Product> saleProducts = productService.getProductsOnSale();
        model.addAttribute("saleProducts", saleProducts);
        
        return "index";
    }
    
    @GetMapping("/products")
    public String products(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String subcategory,
            @RequestParam(required = false) String brand,
            @RequestParam(required = false) String minPrice,
            @RequestParam(required = false) String maxPrice,
            @RequestParam(required = false) String color,
            @RequestParam(required = false) String productSize,
            @RequestParam(required = false) String search,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int pageSize,
            Model model) {
        
        Pageable pageable = PageRequest.of(page, pageSize);
        
        if (search != null && !search.trim().isEmpty()) {
            model.addAttribute("products", productService.searchProducts(search, pageable));
            model.addAttribute("searchQuery", search);
        } else {
            // Apply filters
            Product.Category categoryEnum = null;
            Product.Subcategory subcategoryEnum = null;
            Product.Size sizeEnum = null;
            
            if (category != null && !category.isEmpty()) {
                try {
                    categoryEnum = Product.Category.valueOf(category.toUpperCase());
                } catch (IllegalArgumentException e) {
                    // Invalid category, ignore
                }
            }
            
            if (subcategory != null && !subcategory.isEmpty()) {
                try {
                    subcategoryEnum = Product.Subcategory.valueOf(subcategory.toUpperCase());
                } catch (IllegalArgumentException e) {
                    // Invalid subcategory, ignore
                }
            }
            
            if (productSize != null && !productSize.isEmpty()) {
                try {
                    sizeEnum = Product.Size.valueOf(productSize.toUpperCase());
                } catch (IllegalArgumentException e) {
                    // Invalid size, ignore
                }
            }
            
            model.addAttribute("products", productService.getProductsByFilters(
                    categoryEnum, subcategoryEnum, brand, 
                    minPrice != null ? new java.math.BigDecimal(minPrice) : null,
                    maxPrice != null ? new java.math.BigDecimal(maxPrice) : null,
                    color, sizeEnum, pageable));
        }
        
        // Add filter options
        model.addAttribute("categories", Product.Category.values());
        model.addAttribute("subcategories", Product.Subcategory.values());
        model.addAttribute("sizes", Product.Size.values());
        
        return "products";
    }
    
    @GetMapping("/product/{id}")
    public String productDetail(@RequestParam Long id, Model model) {
        Product product = productService.getProductById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        
        model.addAttribute("product", product);
        
        // Get related products
        List<Product> relatedProducts = productService.getRelatedProducts(id, product.getCategory());
        model.addAttribute("relatedProducts", relatedProducts);
        
        return "product-detail";
    }
    
    @GetMapping("/about")
    public String about() {
        return "about";
    }
    
    @GetMapping("/contact")
    public String contact() {
        return "contact";
    }
}
