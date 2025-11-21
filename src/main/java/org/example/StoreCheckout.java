package org.example;

public class StoreCheckout {
    private final Order _order;
    private IShippingCostCalculator _shippingCalculator;
    private IDiscountStrategy _discountStrategy; // New Strategy

    public StoreCheckout(Order order) {
        _order = order;
        // Default to no discount to avoid NullPointerException
        _discountStrategy = (o) -> 0;
    }

    public void setShippingCalculator(IShippingCostCalculator shippingCalculator) {
        _shippingCalculator = shippingCalculator;
    }

    public void setDiscountStrategy(IDiscountStrategy discountStrategy) {
        _discountStrategy = discountStrategy;
    }

    public double getTotalCost() {
        double productCost = 0;
        for (Product product : _order.getProducts()) {
            productCost += product.getPrice();
        }

        double shippingCost = _shippingCalculator.getShippingCost(_order);
        double discount = _discountStrategy.calculateDiscount(_order);

        return (productCost - discount) + shippingCost;
    }
}