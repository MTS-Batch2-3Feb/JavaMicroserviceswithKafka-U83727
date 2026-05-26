package com.tms.streams;

import com.tms.streams.assignment2.CartProcessor;
import com.tms.streams.assignment2.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Assignment 2: E-Commerce Cart Processing Tests")
class CartProcessorTest {

    private CartProcessor cartProcessor;
    private List<Product> products;

    @BeforeEach
    void setUp() {
        products = Arrays.asList(
                Product.builder().productId(1L).name("Laptop").price(50000.0).inStock(true).discountPercentage(10.0).description("Gaming Laptop").build(),
                Product.builder().productId(2L).name("Mouse").price(500.0).inStock(true).discountPercentage(5.0).description(null).build(),
                Product.builder().productId(3L).name("Keyboard").price(1500.0).inStock(false).discountPercentage(15.0).description("Mechanical Keyboard").build(),
                Product.builder().productId(4L).name("Monitor").price(15000.0).inStock(true).discountPercentage(20.0).description("4K Monitor").build(),
                Product.builder().productId(5L).name("Headphones").price(2000.0).inStock(true).discountPercentage(0.0).description(null).build(),
                Product.builder().productId(6L).name("Webcam").price(3000.0).inStock(false).discountPercentage(10.0).description("HD Webcam").build()
        );
        cartProcessor = new CartProcessor(products);
    }

    @Test
    @DisplayName("Should remove out-of-stock products")
    void shouldRemoveOutOfStockProducts() {
        List<Product> result = cartProcessor.removeOutOfStockProducts();

        assertThat(result).hasSize(4);
        assertThat(result).allMatch(Product::getInStock);
    }

    @Test
    @DisplayName("Should calculate total cart amount with discounts")
    void shouldCalculateTotalCartAmount() {
        double total = cartProcessor.calculateTotalCartAmount();

        // Laptop: 50000 - 10% = 45000
        // Mouse: 500 - 5% = 475
        // Monitor: 15000 - 20% = 12000
        // Headphones: 2000 - 0% = 2000
        // Total = 59475
        assertThat(total).isEqualTo(59475.0);
    }

    @Test
    @DisplayName("Should find most expensive product")
    void shouldFindMostExpensiveProduct() {
        Optional<Product> result = cartProcessor.findMostExpensiveProduct();

        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo("Laptop");
        assertThat(result.get().getPrice()).isEqualTo(50000.0);
    }

    @Test
    @DisplayName("Should sort products by price")
    void shouldSortProductsByPrice() {
        List<Product> result = cartProcessor.sortProductsByPrice();

        assertThat(result).hasSize(4);
        assertThat(result.get(0).getPrice()).isEqualTo(500.0);
        assertThat(result.get(result.size() - 1).getPrice()).isEqualTo(50000.0);
    }

    @Test
    @DisplayName("Should get products with final price")
    void shouldGetProductsWithFinalPrice() {
        Map<String, Double> result = cartProcessor.getProductsWithFinalPrice();

        assertThat(result).hasSize(4);
        assertThat(result.get("Laptop")).isEqualTo(45000.0);
        assertThat(result.get("Monitor")).isEqualTo(12000.0);
    }

    @Test
    @DisplayName("Should handle null descriptions using Optional")
    void shouldHandleNullDescriptions() {
        List<String> descriptions = cartProcessor.getProductDescriptions();

        assertThat(descriptions).hasSize(4);
        assertThat(descriptions).contains("No description available");
    }

    @Test
    @DisplayName("Should calculate GST correctly")
    void shouldCalculateGST() {
        double gst = cartProcessor.calculateGST();

        // 18% of 59475 = 10705.5
        assertThat(gst).isEqualTo(10705.5);
    }

    @Test
    @DisplayName("Should calculate delivery charges")
    void shouldCalculateDeliveryCharges() {
        double delivery = cartProcessor.calculateDeliveryCharges();

        // Total > 500, so free delivery
        assertThat(delivery).isEqualTo(0.0);
    }

    @Test
    @DisplayName("Should apply coupon discount")
    void shouldApplyCouponDiscount() {
        double discount = cartProcessor.applyCouponDiscount("SAVE10", 10.0);

        // 10% of 59475 = 5947.5
        assertThat(discount).isEqualTo(5947.5);
    }

    @Test
    @DisplayName("Should calculate final amount with all charges")
    void shouldCalculateFinalAmount() {
        double finalAmount = cartProcessor.calculateFinalAmount("SAVE10", 10.0);

        // Subtotal: 59475
        // GST: 10705.5
        // Delivery: 0
        // Coupon: -5947.5
        // Total: 64233.0
        assertThat(finalAmount).isEqualTo(64233.0);
    }

    @Test
    @DisplayName("Should get cart summary")
    void shouldGetCartSummary() {
        CartProcessor.CartSummary summary = cartProcessor.getCartSummary("SAVE10", 10.0);

        assertThat(summary.getSubtotal()).isEqualTo(59475.0);
        assertThat(summary.getGst()).isEqualTo(10705.5);
        assertThat(summary.getDeliveryCharges()).isEqualTo(0.0);
        assertThat(summary.getCouponDiscount()).isEqualTo(5947.5);
        assertThat(summary.getTotalAmount()).isEqualTo(64233.0);
        assertThat(summary.getItemCount()).isEqualTo(4);
    }

    @Test
    @DisplayName("Should calculate total savings")
    void shouldCalculateTotalSavings() {
        double savings = cartProcessor.calculateTotalSavings();

        // Laptop: 5000, Mouse: 25, Monitor: 3000 = 8025
        assertThat(savings).isEqualTo(8025.0);
    }
}
