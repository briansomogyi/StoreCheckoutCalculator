package org.example;

public class SameDayCostCalculator implements IShippingCostCalculator {
    private final double BasePrice = 15;
    private final double MaxFreeWeight = 10;
    private final double PricePerKg = 5;


    @Override
    public double getShippingCost(Order order) {
        var totalWeight = 0;
        for (Product product : order.getProducts()) {
            totalWeight += (int) product.getWeight();
        }

        var totalCost = BasePrice;
        if (totalWeight > MaxFreeWeight) {
            totalCost += (totalWeight - MaxFreeWeight) * PricePerKg;
        }

        return totalCost;
    }
}