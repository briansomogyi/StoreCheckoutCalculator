package org.example;

public class ChildrensDayDiscountStrategy implements IDiscountStrategy {
    @Override
    public double calculateDiscount(Order order) {
        double discount = 0;
        for (Product product : order.getProducts()) {
            // 60% discount on Toys
            if (product.getType() == ProductType.TOY) {
                discount += product.getPrice() * 0.60;
            }
        }
        return discount;
    }
}