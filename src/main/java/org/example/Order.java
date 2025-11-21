package org.example;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private final List<Product> _products = new ArrayList<Product>();
    private final double _distanceToDestination = 10;

    public void addProduct(Product product) {
        _products.add(product);
    }

    public List<Product> getProducts() {
        return _products;
    }

    public double getDistanceToDestination() {
        return _distanceToDestination;
    }
}