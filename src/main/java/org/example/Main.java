package org.example;

public class Main {
    public static void main(String[] args) {
        // Updated with ProductType
        Product product1 = new Product("Laptop", 2, 2400, ProductType.ELECTRONICS);
        Product product2 = new Product("IPhone 15", 0.500, 6000, ProductType.ELECTRONICS);
        Product product3 = new Product("Giant Teddy Bear", 5, 1200, ProductType.TOY);

        Order order = new Order();
        order.addProduct(product1);
        order.addProduct(product2);
        order.addProduct(product3);

        IShippingCostCalculator fanCurier = new FanCurierCostCalculator();

        StoreCheckout checkout = new StoreCheckout(order);
        checkout.setShippingCalculator(fanCurier);

        // Apply Black Friday Strategy
        System.out.println("Applying Black Friday Discounts:");
        checkout.setDiscountStrategy(new BlackFridayDiscountStrategy());
        System.out.println("Total Cost: " + checkout.getTotalCost());

        // Apply Children's Day Strategy
        System.out.println("\nApplying 1st of June Discounts:");
        checkout.setDiscountStrategy(new ChildrensDayDiscountStrategy());
        System.out.println("Total Cost: " + checkout.getTotalCost());
    }
}