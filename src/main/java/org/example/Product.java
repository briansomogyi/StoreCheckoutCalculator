package org.example;

public class Product {
    private final String _name;
    private final double _weight;
    private final double _price;
    private final ProductType _type; // New field

    // Updated constructor
    public Product(String name, double weight, double price, ProductType type) {
        _name = name;
        _weight = weight;
        _price = price;
        _type = type;
    }

    public String getName() {
        return _name;
    }

    public double getWeight() {
        return _weight;
    }

    public double getPrice() {
        return _price;
    }

    public ProductType getType() {
        return _type;
    } // New getter
}