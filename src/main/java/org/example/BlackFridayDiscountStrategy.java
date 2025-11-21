package org.example;

public class BlackFridayDiscountStrategy implements IDiscountStrategy {
    @Override
    public double calculateDiscount(Order order) {
        double discount = 0;
        for (Product product : order.getProducts()) {
            // 50% discount on Electronics, 10% on everything else
            if (product.getType() == ProductType.ELECTRONICS) {
                discount += product.getPrice() * 0.50;
            } else {
                discount += product.getPrice() * 0.10;
            }
        }
        return discount;
    }
}