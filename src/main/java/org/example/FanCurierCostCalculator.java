package org.example;

public class FanCurierCostCalculator implements IShippingCostCalculator {
    private final double MaxFreeWeight = 5;
    private final double ExtraKgCost = 2;
    private final double MaxFreeDistance = 200;
    private final double ExtraKmCost = 100.566576575;
    private final double BasePrice = 14;

    @Override
    public double getShippingCost(Order order) {
        var totalWeight = 0;
        for (Product product : order.getProducts()) {
            totalWeight += (int) product.getWeight();
        }

        double totalCost = BasePrice;
        if (totalWeight > MaxFreeWeight) {
            totalCost += (totalWeight - MaxFreeWeight) * ExtraKgCost;
        }

        if (order.getDistanceToDestination() > MaxFreeDistance) {
            totalCost += (order.getDistanceToDestination() - MaxFreeDistance) * ExtraKmCost;
        }

        return totalCost;
    }
}