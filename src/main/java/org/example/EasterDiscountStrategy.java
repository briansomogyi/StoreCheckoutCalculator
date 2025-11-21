package org.example;

public class EasterDiscountStrategy implements IDiscountStrategy {
    @Override
    public double calculateDiscount(Order order) {
        // Flat 10% off everything
        double totalProductPrice = order.getProducts().stream().mapToDouble(Product::getPrice).sum();
        return totalProductPrice * 0.10;
    }
}