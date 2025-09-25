package com.luxuryshopping.service;

import com.luxuryshopping.entity.Product;
import com.luxuryshopping.entity.User;
import com.luxuryshopping.repository.ProductRepository;
import com.luxuryshopping.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@Service
public class DataInitializationService implements CommandLineRunner {
    
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    
    public DataInitializationService(ProductRepository productRepository, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.productRepository = productRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }
    
    @Override
    public void run(String... args) throws Exception {
        if (productRepository.count() == 0) {
            initializeProducts();
        }
        
        if (userRepository.count() == 0) {
            initializeUsers();
        }
    }
    
    private void initializeProducts() {
        List<Product> products = Arrays.asList(
            // Dresses
            createProduct("Elegant Evening Gown", "A stunning floor-length evening gown with intricate beadwork and a flowing silhouette perfect for special occasions.", 
                new BigDecimal("899.99"), new BigDecimal("1199.99"), 
                "https://images.unsplash.com/photo-1595777457583-95e059d581b8?ixlib=rb-4.0.3&auto=format&fit=crop&w=500&q=80",
                Product.Category.DRESSES, Product.Subcategory.EVENING_DRESSES, "Luxury Fashion House", 
                Product.Size.M, "Black", "Silk", new BigDecimal("0.8"), "Length: 150cm", "Dry clean only", 
                true, false, true, 25, 4.8, 24),
                
            createProduct("Cocktail Party Dress", "A sophisticated cocktail dress with a flattering A-line silhouette and elegant details.", 
                new BigDecimal("599.99"), new BigDecimal("799.99"), 
                "https://images.unsplash.com/photo-1515372039744-b8f02a3ae446?ixlib=rb-4.0.3&auto=format&fit=crop&w=500&q=80",
                Product.Category.DRESSES, Product.Subcategory.COCKTAIL_DRESSES, "Elegance Co.", 
                Product.Size.L, "Navy Blue", "Polyester", new BigDecimal("0.6"), "Length: 100cm", "Machine wash cold", 
                true, true, false, 15, 4.6, 18),
                
            createProduct("Casual Summer Dress", "A breezy summer dress perfect for daytime events and casual outings.", 
                new BigDecimal("299.99"), new BigDecimal("399.99"), 
                "https://images.unsplash.com/photo-1594633312681-425c7b97ccd1?ixlib=rb-4.0.3&auto=format&fit=crop&w=500&q=80",
                Product.Category.DRESSES, Product.Subcategory.CASUAL_DRESSES, "Summer Style", 
                Product.Size.S, "Floral Print", "Cotton", new BigDecimal("0.4"), "Length: 80cm", "Machine wash", 
                false, true, false, 30, 4.4, 12),
                
            // Jewelry
            createProduct("Diamond Pearl Necklace", "An exquisite pearl necklace with diamond accents, handcrafted for the discerning woman.", 
                new BigDecimal("1299.99"), new BigDecimal("1599.99"), 
                "https://images.unsplash.com/photo-1515562141207-7a88fb7ce338?ixlib=rb-4.0.3&auto=format&fit=crop&w=500&q=80",
                Product.Category.JEWELRY, Product.Subcategory.NECKLACES, "Royal Jewelers", 
                Product.Size.MEDIUM, "White Gold", "Pearl & Diamond", new BigDecimal("0.05"), "Length: 45cm", "Store in jewelry box", 
                true, false, true, 8, 4.9, 15),
                
            createProduct("Gold Statement Earrings", "Bold and beautiful gold earrings that make a statement at any event.", 
                new BigDecimal("799.99"), new BigDecimal("999.99"), 
                "https://images.unsplash.com/photo-1605100804763-247f67b3557e?ixlib=rb-4.0.3&auto=format&fit=crop&w=500&q=80",
                Product.Category.JEWELRY, Product.Subcategory.EARRINGS, "Gold Masters", 
                Product.Size.MEDIUM, "Gold", "18K Gold", new BigDecimal("0.03"), "Length: 3cm", "Store in jewelry box", 
                true, true, false, 12, 4.7, 22),
                
            createProduct("Elegant Diamond Ring", "A timeless diamond ring that symbolizes love and commitment.", 
                new BigDecimal("2499.99"), new BigDecimal("2999.99"), 
                "https://images.unsplash.com/photo-1603561596112-db0b0a0b0b0b?ixlib=rb-4.0.3&auto=format&fit=crop&w=500&q=80",
                Product.Category.JEWELRY, Product.Subcategory.RINGS, "Diamond House", 
                Product.Size.MEDIUM, "White Gold", "Diamond & White Gold", new BigDecimal("0.02"), "Size: 6", "Store in jewelry box", 
                true, false, true, 5, 4.9, 8),
                
            // Accessories
            createProduct("Luxury Silk Scarf", "A premium silk scarf with intricate patterns, perfect for adding elegance to any outfit.", 
                new BigDecimal("199.99"), new BigDecimal("299.99"), 
                "https://images.unsplash.com/photo-1583394838336-acd977736f90?ixlib=rb-4.0.3&auto=format&fit=crop&w=500&q=80",
                Product.Category.ACCESSORIES, Product.Subcategory.SCARVES, "Silk Masters", 
                Product.Size.MEDIUM, "Multi-color", "100% Silk", new BigDecimal("0.1"), "90x90cm", "Dry clean only", 
                false, true, true, 20, 4.5, 16),
                
            createProduct("Designer Leather Handbag", "A sophisticated leather handbag that combines style and functionality.", 
                new BigDecimal("899.99"), new BigDecimal("1199.99"), 
                "https://images.unsplash.com/photo-1553062407-98eeb64c6a62?ixlib=rb-4.0.3&auto=format&fit=crop&w=500&q=80",
                Product.Category.BAGS, Product.Subcategory.HANDBAGS, "Leather Craft", 
                Product.Size.MEDIUM, "Brown", "Genuine Leather", new BigDecimal("0.8"), "30x20x15cm", "Clean with leather conditioner", 
                true, false, false, 10, 4.6, 14),
                
            createProduct("Luxury Watch", "A precision timepiece that combines Swiss craftsmanship with modern design.", 
                new BigDecimal("1999.99"), new BigDecimal("2499.99"), 
                "https://images.unsplash.com/photo-1523275335684-37898b6baf30?ixlib=rb-4.0.3&auto=format&fit=crop&w=500&q=80",
                Product.Category.JEWELRY, Product.Subcategory.WATCHES, "Time Masters", 
                Product.Size.MEDIUM, "Silver", "Stainless Steel", new BigDecimal("0.15"), "Case: 40mm", "Avoid water", 
                true, true, true, 6, 4.8, 11),
                
            createProduct("Elegant Clutch Bag", "A chic clutch bag perfect for evening events and special occasions.", 
                new BigDecimal("399.99"), new BigDecimal("599.99"), 
                "https://images.unsplash.com/photo-1553062407-98eeb64c6a62?ixlib=rb-4.0.3&auto=format&fit=crop&w=500&q=80",
                Product.Category.BAGS, Product.Subcategory.CLUTCHES, "Evening Elegance", 
                Product.Size.SMALL, "Black", "Satin", new BigDecimal("0.2"), "25x15x5cm", "Spot clean only", 
                false, true, false, 18, 4.3, 9)
        );
        
        productRepository.saveAll(products);
    }
    
    private void initializeUsers() {
        User admin = new User();
        admin.setFirstName("Admin");
        admin.setLastName("User");
        admin.setEmail("admin@luxurypro.com");
        admin.setPassword(passwordEncoder.encode("admin123"));
        admin.setPhoneNumber("+1234567890");
        admin.setRole(User.Role.ADMIN);
        admin.setIsActive(true);
        admin.setEmailVerified(true);
        
        userRepository.save(admin);
        
        User customer = new User();
        customer.setFirstName("Jane");
        customer.setLastName("Smith");
        customer.setEmail("jane@example.com");
        customer.setPassword(passwordEncoder.encode("password123"));
        customer.setPhoneNumber("+1987654321");
        customer.setRole(User.Role.CUSTOMER);
        customer.setIsActive(true);
        customer.setEmailVerified(true);
        
        userRepository.save(customer);
    }
    
    private Product createProduct(String name, String description, BigDecimal price, BigDecimal originalPrice, 
                                String imageUrl, Product.Category category, Product.Subcategory subcategory, 
                                String brand, Product.Size size, String color, String material, 
                                BigDecimal weight, String dimensions, String careInstructions, 
                                boolean isFeatured, boolean isNewArrival, boolean isOnSale, 
                                Integer stockQuantity, Double averageRating, Integer reviewCount) {
        Product product = new Product();
        product.setName(name);
        product.setDescription(description);
        product.setPrice(price);
        product.setOriginalPrice(originalPrice);
        product.setImageUrl(imageUrl);
        product.setCategory(category);
        product.setSubcategory(subcategory);
        product.setBrand(brand);
        product.setSize(size);
        product.setColor(color);
        product.setMaterial(material);
        product.setWeight(weight);
        product.setDimensions(dimensions);
        product.setCareInstructions(careInstructions);
        product.setIsFeatured(isFeatured);
        product.setIsNewArrival(isNewArrival);
        product.setIsOnSale(isOnSale);
        product.setStockQuantity(stockQuantity);
        product.setAverageRating(averageRating);
        product.setReviewCount(reviewCount);
        
        if (isOnSale) {
            product.setDiscountPercentage(calculateDiscountPercentage(price, originalPrice));
        }
        
        return product;
    }
    
    private Integer calculateDiscountPercentage(BigDecimal price, BigDecimal originalPrice) {
        if (originalPrice.compareTo(price) > 0) {
            return originalPrice.subtract(price)
                    .divide(originalPrice, 2, BigDecimal.ROUND_HALF_UP)
                    .multiply(new BigDecimal("100"))
                    .intValue();
        }
        return 0;
    }
}
