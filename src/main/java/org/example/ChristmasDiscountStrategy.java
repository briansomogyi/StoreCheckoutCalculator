package org.example;

public class ChristmasDiscountStrategy implements IDiscountStrategy {
    @Override
    public double calculateDiscount(Order order) {
        double totalProductPrice = order.getProducts().stream().mapToDouble(Product::getPrice).sum();

        // Flat 15% off, plus extra if spending over 5000
        double discount = totalProductPrice * 0.15;

        if (totalProductPrice > 5000) {
            discount += 200; // Extra coupon logic
        }

        return discount;
    }
}