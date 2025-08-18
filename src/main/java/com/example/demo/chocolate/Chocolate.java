package com.example.demo.chocolate;

public class Chocolate {
    private int id;
    private String name;
    private double price;

    // Default constructor (needed for JSON mapping)
    public Chocolate() {}

    // Constructor with id, name, price
    public Chocolate(int id, String name, double price, ChocolateType type) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

        public Chocolate(int id, String name, double price, ChocolateType type, String imagePath) {

    }


    // Getters and setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
}
