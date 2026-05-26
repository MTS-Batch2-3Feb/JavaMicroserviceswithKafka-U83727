package com.tms.restapi.assignment2.controller;

import com.tms.restapi.assignment2.entity.Product;
import com.tms.restapi.assignment2.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Product REST Controller
 * E-Commerce Product Inventory Management
 */
@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    /**
     * POST /api/products - Add new product
     */
    @PostMapping
    public ResponseEntity<Map<String, Object>> addProduct(@RequestBody Product product) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            Product savedProduct = productService.addProduct(product);
            response.put("success", true);
            response.put("message", "Product added successfully");
            response.put("data", savedProduct);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (IllegalArgumentException e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }

    /**
     * GET /api/products - Get all products
     */
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllProducts() {
        List<Product> products = productService.getAllProducts();
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Products retrieved successfully");
        response.put("count", products.size());
        response.put("data", products);
        
        return ResponseEntity.ok(response);
    }

    /**
     * GET /api/products/{id} - Get product by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getProductById(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            Product product = productService.getProductById(id);
            response.put("success", true);
            response.put("message", "Product found");
            response.put("data", product);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    /**
     * PUT /api/products/{id}/quantity - Update product quantity
     */
    @PutMapping("/{id}/quantity")
    public ResponseEntity<Map<String, Object>> updateProductQuantity(
            @PathVariable Long id,
            @RequestParam Integer quantity) {
        
        Map<String, Object> response = new HashMap<>();
        
        try {
            Product updatedProduct = productService.updateProductQuantity(id, quantity);
            response.put("success", true);
            response.put("message", "Product quantity updated successfully");
            response.put("data", updatedProduct);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }

    /**
     * PUT /api/products/{id} - Update complete product
     */
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateProduct(
            @PathVariable Long id,
            @RequestBody Product product) {
        
        Map<String, Object> response = new HashMap<>();
        
        try {
            Product updatedProduct = productService.updateProduct(id, product);
            response.put("success", true);
            response.put("message", "Product updated successfully");
            response.put("data", updatedProduct);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }

    /**
     * DELETE /api/products/{id} - Delete product
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteProduct(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            productService.deleteProduct(id);
            response.put("success", true);
            response.put("message", "Product deleted successfully");
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    /**
     * GET /api/products/category/{category} - Get products by category
     */
    @GetMapping("/category/{category}")
    public ResponseEntity<Map<String, Object>> getProductsByCategory(@PathVariable String category) {
        List<Product> products = productService.getProductsByCategory(category);
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Products retrieved for category: " + category);
        response.put("count", products.size());
        response.put("data", products);
        
        return ResponseEntity.ok(response);
    }

    /**
     * GET /api/products/low-stock - Get low stock products
     */
    @GetMapping("/low-stock")
    public ResponseEntity<Map<String, Object>> getLowStockProducts(@RequestParam(defaultValue = "10") Integer threshold) {
        List<Product> products = productService.getLowStockProducts(threshold);
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Low stock products retrieved");
        response.put("threshold", threshold);
        response.put("count", products.size());
        response.put("data", products);
        
        return ResponseEntity.ok(response);
    }

    /**
     * GET /api/products/stats - Get inventory statistics
     */
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getInventoryStats() {
        Map<String, Object> stats = productService.getInventoryStats();
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Inventory statistics retrieved");
        response.put("data", stats);
        
        return ResponseEntity.ok(response);
    }
}
