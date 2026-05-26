package com.tms.streams.assignment2;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Optional;

/**
 * Assignment 2: E-Commerce Cart Processing
 * Real-world use case: Amazon, Flipkart, Myntra cart systems
 */
@Data
@Builder
@AllArgsConstructor
public class Product {
    private Long productId;
    private String name;
    private Double price;
    private Boolean inStock;
    private Double discountPercentage;
    private String description; // Can be null

    public Product(String mouse, int i, int i1, boolean inStock, String wireless_mouse) {
    }

    /**
     * Calculate discounted price
     */
    public Double getDiscountedPrice() {
        if (discountPercentage == null || discountPercentage == 0) {
            return price;
        }
        return price - (price * discountPercentage / 100);
    }

    /**
     * Get description safely using Optional
     */
    public String getDescriptionOrDefault() {
        return Optional.ofNullable(description).orElse("No description available");
    }

    /**
     * Check if product has discount
     */
    public boolean hasDiscount() {
        return discountPercentage != null && discountPercentage > 0;
    }
}
