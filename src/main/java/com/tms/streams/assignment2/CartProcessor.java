package com.tms.streams.assignment2;

import java.util.*;
import java.util.stream.Collectors;

/**
 * E-Commerce Cart Processing Engine
 * Demonstrates: Streams, Optional, Business logic, Real-world pricing
 */
public class CartProcessor {

    private static final double GST_RATE = 18.0; // 18% GST
    private static final double DELIVERY_CHARGE = 50.0;
    private static final double FREE_DELIVERY_THRESHOLD = 500.0;

    private final List<Product> cart;

    public CartProcessor(List<Product> cart) {
        this.cart = cart;
    }

    /**
     * Task 1: Remove out-of-stock products
     */
    public List<Product> removeOutOfStockProducts() {
        return cart.stream()
                .filter(Product::getInStock)
                .collect(Collectors.toList());
    }

    /**
     * Task 2: Apply discount on products
     */
    public List<Product> getProductsWithDiscount() {
        return cart.stream()
                .filter(Product::getInStock)
                .collect(Collectors.toList());
    }

    /**
     * Task 3: Calculate total cart amount (after discount)
     */
    public double calculateTotalCartAmount() {
        return cart.stream()
                .filter(Product::getInStock)
                .mapToDouble(Product::getDiscountedPrice)
                .sum();
    }

    /**
     * Task 4: Find most expensive product
     */
    public Optional<Product> findMostExpensiveProduct() {
        return cart.stream()
                .filter(Product::getInStock)
                .max(Comparator.comparing(Product::getPrice));
    }

    /**
     * Task 5: Sort products by price
     */
    public List<Product> sortProductsByPrice() {
        return cart.stream()
                .filter(Product::getInStock)
                .sorted(Comparator.comparing(Product::getPrice))
                .collect(Collectors.toList());
    }

    /**
     * Task 6: Display products with final discounted price
     */
    public Map<String, Double> getProductsWithFinalPrice() {
        return cart.stream()
                .filter(Product::getInStock)
                .collect(Collectors.toMap(
                        Product::getName,
                        Product::getDiscountedPrice
                ));
    }

    /**
     * Task 7: Handle null product description using Optional
     */
    public List<String> getProductDescriptions() {
        return cart.stream()
                .filter(Product::getInStock)
                .map(Product::getDescriptionOrDefault)
                .collect(Collectors.toList());
    }

    /**
     * Bonus Task 1: Calculate GST
     */
    public double calculateGST() {
        double totalAmount = calculateTotalCartAmount();
        return totalAmount * GST_RATE / 100;
    }

    /**
     * Bonus Task 2: Calculate delivery charges
     */
    public double calculateDeliveryCharges() {
        double totalAmount = calculateTotalCartAmount();
        return totalAmount >= FREE_DELIVERY_THRESHOLD ? 0.0 : DELIVERY_CHARGE;
    }

    /**
     * Bonus Task 3: Apply coupon discount
     */
    public double applyCouponDiscount(String couponCode, double discountPercentage) {
        double totalAmount = calculateTotalCartAmount();
        if (couponCode != null && !couponCode.isEmpty()) {
            return totalAmount * discountPercentage / 100;
        }
        return 0.0;
    }

    /**
     * Calculate final payable amount
     */
    public double calculateFinalAmount(String couponCode, double couponDiscount) {
        double cartTotal = calculateTotalCartAmount();
        double gst = calculateGST();
        double delivery = calculateDeliveryCharges();
        double coupon = applyCouponDiscount(couponCode, couponDiscount);
        
        return cartTotal + gst + delivery - coupon;
    }

    /**
     * Get cart summary
     */
    public CartSummary getCartSummary(String couponCode, double couponDiscount) {
        double subtotal = calculateTotalCartAmount();
        double gst = calculateGST();
        double delivery = calculateDeliveryCharges();
        double coupon = applyCouponDiscount(couponCode, couponDiscount);
        double total = subtotal + gst + delivery - coupon;

        return CartSummary.builder()
                .subtotal(subtotal)
                .gst(gst)
                .deliveryCharges(delivery)
                .couponDiscount(coupon)
                .totalAmount(total)
                .itemCount(removeOutOfStockProducts().size())
                .build();
    }

    /**
     * Get products with maximum discount
     */
    public List<Product> getProductsWithMaxDiscount() {
        return cart.stream()
                .filter(Product::getInStock)
                .filter(Product::hasDiscount)
                .sorted(Comparator.comparing(Product::getDiscountPercentage).reversed())
                .collect(Collectors.toList());
    }

    /**
     * Calculate total savings
     */
    public double calculateTotalSavings() {
        return cart.stream()
                .filter(Product::getInStock)
                .filter(Product::hasDiscount)
                .mapToDouble(p -> p.getPrice() - p.getDiscountedPrice())
                .sum();
    }

    @lombok.Data
    @lombok.Builder
    public static class CartSummary {
        private double subtotal;
        private double gst;
        private double deliveryCharges;
        private double couponDiscount;
        private double totalAmount;
        private int itemCount;
    }


    // ==================== DEMO MAIN METHOD ====================
    public static void main(String[] args) {
        System.out.println("=".repeat(80));
        System.out.println("ASSIGNMENT 2: E-Commerce Cart Processing Demo");
        System.out.println("=".repeat(80));
        System.out.println();

        // Create sample cart
        List<Product> cart = Arrays.asList(
                new Product("Laptop", 50000, 10, true, "High-performance laptop"),
                new Product("Mouse", 500, 0, true, "Wireless mouse"),
                new Product("Keyboard", 1500, 15, true, null),
                new Product("Monitor", 15000, 5, true, "24-inch LED monitor"),
                new Product("Headphones", 2000, 20, false, "Noise-cancelling headphones"),
                new Product("USB Cable", 200, 0, true, "USB-C cable"),
                new Product("Webcam", 3000, 10, true, "HD webcam"),
                new Product("Speaker", 4000, 0, false, "Bluetooth speaker")
        );

        CartProcessor processor = new CartProcessor(cart);

        // Display all products
        System.out.println("🛒 SHOPPING CART:");
        System.out.println("-".repeat(80));
        cart.forEach(p -> System.out.printf("%-15s | $%,8.2f | %2d%% off | %s%n",
                p.getName(), p.getPrice(), p.getDiscountPercentage(),
                p.getInStock() ? "In Stock" : "Out of Stock"));
        System.out.println();

        // Task 1: Remove out of stock
        System.out.println("1️⃣  AVAILABLE PRODUCTS (In Stock):");
        System.out.println("-".repeat(80));
        List<Product> available = processor.removeOutOfStockProducts();
        available.forEach(p -> System.out.printf("   %-15s | $%,8.2f%n",
                p.getName(), p.getPrice()));
        System.out.println("   Total: " + available.size() + " products");
        System.out.println();

        // Task 2 & 3: Products with discount and total
        System.out.println("2️⃣  PRODUCTS WITH DISCOUNTED PRICES:");
        System.out.println("-".repeat(80));
        List<Product> withDiscount = processor.getProductsWithDiscount();
        withDiscount.forEach(p -> System.out.printf("   %-15s | Original: $%,8.2f | Discounted: $%,8.2f | Save: $%,6.2f%n",
                p.getName(), p.getPrice(), p.getDiscountedPrice(),
                p.getPrice() - p.getDiscountedPrice()));
        System.out.println();

        System.out.println("3️⃣  CART TOTAL:");
        System.out.println("-".repeat(80));
        double cartTotal = processor.calculateTotalCartAmount();
        System.out.printf("   Subtotal (after discounts): $%,.2f%n", cartTotal);
        System.out.println();

        // Task 4: Most expensive product
        System.out.println("4️⃣  MOST EXPENSIVE PRODUCT:");
        System.out.println("-".repeat(80));
        processor.findMostExpensiveProduct().ifPresent(p ->
                System.out.printf("   %s | $%,.2f%n", p.getName(), p.getPrice()));
        System.out.println();

        // Task 5: Sort by price
        System.out.println("5️⃣  PRODUCTS SORTED BY PRICE:");
        System.out.println("-".repeat(80));
        List<Product> sorted = processor.sortProductsByPrice();
        sorted.forEach(p -> System.out.printf("   %-15s | $%,8.2f%n",
                p.getName(), p.getPrice()));
        System.out.println();

        // Task 6: Final prices
        System.out.println("6️⃣  FINAL DISCOUNTED PRICES:");
        System.out.println("-".repeat(80));
        Map<String, Double> finalPrices = processor.getProductsWithFinalPrice();
        finalPrices.forEach((name, price) ->
                System.out.printf("   %-15s: $%,8.2f%n", name, price));
        System.out.println();

        // Task 7: Descriptions with Optional
        System.out.println("7️⃣  PRODUCT DESCRIPTIONS:");
        System.out.println("-".repeat(80));
        List<String> descriptions = processor.getProductDescriptions();
        for (int i = 0; i < available.size(); i++) {
            System.out.printf("   %-15s: %s%n", available.get(i).getName(), descriptions.get(i));
        }
        System.out.println();

        // Bonus: Complete cart summary
        System.out.println("📊 COMPLETE CART SUMMARY:");
        System.out.println("-".repeat(80));
        String couponCode = "SAVE10";
        double couponDiscount = 10.0;
        CartSummary summary = processor.getCartSummary(couponCode, couponDiscount);
        
        System.out.printf("   Items in Cart: %d%n", summary.getItemCount());
        System.out.printf("   Subtotal: $%,.2f%n", summary.getSubtotal());
        System.out.printf("   GST (18%%): $%,.2f%n", summary.getGst());
        System.out.printf("   Delivery Charges: $%,.2f%n", summary.getDeliveryCharges());
        System.out.printf("   Coupon Discount (%s): -$%,.2f%n", couponCode, summary.getCouponDiscount());
        System.out.println("   " + "-".repeat(40));
        System.out.printf("   TOTAL PAYABLE: $%,.2f%n", summary.getTotalAmount());
        System.out.println();

        double totalSavings = processor.calculateTotalSavings() + summary.getCouponDiscount();
        System.out.printf("   💰 You Saved: $%,.2f%n", totalSavings);
        System.out.println();

        System.out.println("=".repeat(80));
        System.out.println("✅ Assignment 2 Demo Completed!");
        System.out.println("=".repeat(80));
    }
}
