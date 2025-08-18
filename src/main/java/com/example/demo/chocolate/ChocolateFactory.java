package com.example.demo.chocolate;

public class ChocolateFactory {

    // Factory method to create chocolates
    public Chocolate produceChocolate(int id, String name, double price, ChocolateType type) {
        return new Chocolate(id, name, price, type);
    }
}
