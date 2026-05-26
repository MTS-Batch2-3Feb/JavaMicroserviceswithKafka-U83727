package com.tms.restapi.assignment2.service;

import com.tms.restapi.assignment2.entity.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Product Service Layer
 * Business Logic for Product Inventory Management
 */
@Service
public class ProductService {

    private final List<Product> products = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public ProductService() {
        // Initialize with sample data
        products.add(Product.builder()
                .id(idGenerator.getAndIncrement())
                .name("Laptop")
                .price(50000.0)
                .quantity(15)
                .category("Electronics")
                .build());
        products.add(Product.builder()
                .id(idGenerator.getAndIncrement())
                .name("Mouse")
                .price(500.0)
                .quantity(50)
                .category("Electronics")
                .build());
        products.add(Product.builder()
                .id(idGenerator.getAndIncrement())
                .name("Desk Chair")
                .price(5000.0)
                .quantity(8)
                .category("Furniture")
                .build());
        products.add(Product.builder()
                .id(idGenerator.getAndIncrement())
                .name("Notebook")
                .price(50.0)
                .quantity(100)
                .category("Stationery")
                .build());
    }

    /**
     * Add new product with validation
     */
    public Product addProduct(Product product) {
        // Validation: Price should not be negative
        if (product.getPrice() < 0) {
            throw new IllegalArgumentException("Invalid Price: Price cannot be negative");
        }

        // Validation: Quantity should not be negative
        if (product.getQuantity() < 0) {
            throw new IllegalArgumentException("Invalid Quantity: Quantity cannot be negative");
        }

        // Validation: Name should not be empty
        if (product.getName() == null || product.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid Name: Product name is required");
        }

        // Validation: Category should not be empty
        if (product.getCategory() == null || product.getCategory().trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid Category: Category is required");
        }

        product.setId(idGenerator.getAndIncrement());
        products.add(product);
        return product;
    }

    /**
     * Get all products
     */
    public List<Product> getAllProducts() {
        return new ArrayList<>(products);
    }

    /**
     * Get product by ID
     */
    public Product getProductById(Long id) {
        return products.stream()
                .filter(product -> product.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Product not found with ID: " + id));
    }

    /**
     * Update product quantity with validation
     */
    public Product updateProductQuantity(Long id, Integer quantity) {
        // Validation: Quantity should not be negative
        if (quantity < 0) {
            throw new IllegalArgumentException("Invalid Quantity: Quantity cannot be negative");
        }

        Product product = getProductById(id);
        product.setQuantity(quantity);
        return product;
    }

    /**
     * Update complete product with validation
     */
    public Product updateProduct(Long id, Product updatedProduct) {
        // Validation: Price should not be negative
        if (updatedProduct.getPrice() < 0) {
            throw new IllegalArgumentException("Invalid Price: Price cannot be negative");
        }

        // Validation: Quantity should not be negative
        if (updatedProduct.getQuantity() < 0) {
            throw new IllegalArgumentException("Invalid Quantity: Quantity cannot be negative");
        }

        Product product = getProductById(id);
        product.setName(updatedProduct.getName());
        product.setPrice(updatedProduct.getPrice());
        product.setQuantity(updatedProduct.getQuantity());
        product.setCategory(updatedProduct.getCategory());
        return product;
    }

    /**
     * Delete product
     */
    public void deleteProduct(Long id) {
        boolean removed = products.removeIf(product -> product.getId().equals(id));
        if (!removed) {
            throw new IllegalArgumentException("Product not found with ID: " + id);
        }
    }

    /**
     * Get products by category
     */
    public List<Product> getProductsByCategory(String category) {
        return products.stream()
                .filter(product -> product.getCategory().equalsIgnoreCase(category))
                .toList();
    }

    /**
     * Get low stock products
     */
    public List<Product> getLowStockProducts(Integer threshold) {
        return products.stream()
                .filter(product -> product.getQuantity() <= threshold)
                .toList();
    }

    /**
     * Get inventory statistics
     */
    public Map<String, Object> getInventoryStats() {
        Map<String, Object> stats = new HashMap<>();
        
        stats.put("totalProducts", products.size());
        stats.put("totalValue", products.stream()
                .mapToDouble(p -> p.getPrice() * p.getQuantity())
                .sum());
        stats.put("totalQuantity", products.stream()
                .mapToInt(Product::getQuantity)
                .sum());
        stats.put("averagePrice", products.stream()
                .mapToDouble(Product::getPrice)
                .average()
                .orElse(0.0));
        stats.put("lowStockCount", getLowStockProducts(10).size());
        
        // Category-wise count
        Map<String, Long> categoryCount = new HashMap<>();
        products.forEach(p -> 
            categoryCount.merge(p.getCategory(), 1L, Long::sum)
        );
        stats.put("categoryWiseCount", categoryCount);
        
        return stats;
    }
}
