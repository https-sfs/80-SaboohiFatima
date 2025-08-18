package com.example.demo.chocolate;   // 👈 your package name

import java.util.List;
import com.example.demo.chocolate.Customer;
import com.example.demo.chocolate.Chocolate;

public class Order {
    private final int orderId;
    private final Customer customer;
    private final List<Chocolate> chocolates;
    private final double totalPrice;

    public Order(int orderId, Customer customer, List<Chocolate> chocolates) {
        this.orderId = orderId;
        this.customer = customer;
        this.chocolates = chocolates;
        this.totalPrice = calculateTotal();
    }

    private double calculateTotal() {
        return chocolates.stream().mapToDouble(Chocolate::getPrice).sum();
    }

    // Getters
    public int getOrderId() { return orderId; }
    public Customer getCustomer() { return customer; }
    public List<Chocolate> getChocolates() { return chocolates; }
    public double getTotalPrice() { return totalPrice; }

    @Override
    public String toString() {
        return "Order [orderId=" + orderId + ", customer=" + customer + ", chocolates=" + chocolates + ", totalPrice=" + totalPrice + "]";
    }
}
