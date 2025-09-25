package com.luxuryshopping.service;

import com.luxuryshopping.entity.Product;
import com.luxuryshopping.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProductService {
    
    private final ProductRepository productRepository;
    
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    
    public Page<Product> getAllProducts(Pageable pageable) {
        return productRepository.findAll(pageable);
    }
    
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }
    
    public Page<Product> getProductsByCategory(Product.Category category, Pageable pageable) {
        return productRepository.findByCategory(category, pageable);
    }
    
    public Page<Product> getProductsBySubcategory(Product.Subcategory subcategory, Pageable pageable) {
        return productRepository.findBySubcategory(subcategory, pageable);
    }
    
    public Page<Product> searchProducts(String keyword, Pageable pageable) {
        return productRepository.searchProducts(keyword, pageable);
    }
    
    public Page<Product> getProductsByFilters(
            Product.Category category,
            Product.Subcategory subcategory,
            String brand,
            BigDecimal minPrice,
            BigDecimal maxPrice,
            String color,
            Product.Size size,
            Pageable pageable) {
        return productRepository.findProductsByFilters(
                category, subcategory, brand, minPrice, maxPrice, color, size, pageable);
    }
    
    public List<Product> getFeaturedProducts() {
        return productRepository.findByIsFeaturedTrue();
    }
    
    public List<Product> getNewArrivals() {
        return productRepository.findByIsNewArrivalTrue();
    }
    
    public List<Product> getProductsOnSale() {
        return productRepository.findByIsOnSaleTrue();
    }
    
    public List<Product> getRelatedProducts(Long productId, Product.Category category) {
        return productRepository.findByCategoryAndIdNot(category, productId);
    }
    
    public List<Product> getTopRatedProducts(Double minRating, Pageable pageable) {
        return productRepository.findTopRatedProducts(minRating, pageable);
    }
    
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }
    
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
    
    public boolean productExists(String name) {
        return productRepository.existsByName(name);
    }
    
    public List<Product> getLowStockProducts(Integer maxStock) {
        return productRepository.findLowStockProducts(maxStock);
    }
    
    public List<Product> getAvailableProducts() {
        return productRepository.findByStockQuantityGreaterThan(0);
    }
}
