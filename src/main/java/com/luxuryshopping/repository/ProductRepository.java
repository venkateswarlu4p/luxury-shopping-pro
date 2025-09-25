package com.luxuryshopping.repository;

import com.luxuryshopping.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    // Find products by category
    Page<Product> findByCategory(Product.Category category, Pageable pageable);
    
    // Find products by subcategory
    Page<Product> findBySubcategory(Product.Subcategory subcategory, Pageable pageable);
    
    // Find products by brand
    Page<Product> findByBrandContainingIgnoreCase(String brand, Pageable pageable);
    
    // Find products by price range
    Page<Product> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice, Pageable pageable);
    
    // Find featured products
    List<Product> findByIsFeaturedTrue();
    
    // Find new arrivals
    List<Product> findByIsNewArrivalTrue();
    
    // Find products on sale
    List<Product> findByIsOnSaleTrue();
    
    // Search products by name or description
    @Query("SELECT p FROM Product p WHERE " +
           "LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(p.description) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(p.brand) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<Product> searchProducts(@Param("keyword") String keyword, Pageable pageable);
    
    // Find products by multiple criteria
    @Query("SELECT p FROM Product p WHERE " +
           "(:category IS NULL OR p.category = :category) AND " +
           "(:subcategory IS NULL OR p.subcategory = :subcategory) AND " +
           "(:brand IS NULL OR LOWER(p.brand) LIKE LOWER(CONCAT('%', :brand, '%'))) AND " +
           "(:minPrice IS NULL OR p.price >= :minPrice) AND " +
           "(:maxPrice IS NULL OR p.price <= :maxPrice) AND " +
           "(:color IS NULL OR LOWER(p.color) LIKE LOWER(CONCAT('%', :color, '%'))) AND " +
           "(:size IS NULL OR p.size = :size)")
    Page<Product> findProductsByFilters(
            @Param("category") Product.Category category,
            @Param("subcategory") Product.Subcategory subcategory,
            @Param("brand") String brand,
            @Param("minPrice") BigDecimal minPrice,
            @Param("maxPrice") BigDecimal maxPrice,
            @Param("color") String color,
            @Param("size") Product.Size size,
            Pageable pageable);
    
    // Find related products (same category, different product)
    List<Product> findByCategoryAndIdNot(Product.Category category, Long productId);
    
    // Find products with high ratings
    @Query("SELECT p FROM Product p WHERE p.averageRating >= :minRating ORDER BY p.averageRating DESC")
    List<Product> findTopRatedProducts(@Param("minRating") Double minRating, Pageable pageable);
    
    // Check if product exists by name
    boolean existsByName(String name);
    
    // Find products by stock availability
    List<Product> findByStockQuantityGreaterThan(Integer minStock);
    
    // Find products with low stock
    @Query("SELECT p FROM Product p WHERE p.stockQuantity <= :maxStock AND p.stockQuantity > 0")
    List<Product> findLowStockProducts(@Param("maxStock") Integer maxStock);
}
