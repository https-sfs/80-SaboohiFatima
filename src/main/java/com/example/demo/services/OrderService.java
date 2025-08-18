package com.example.demo.services;

import com.example.demo.chocolate.Customer;
import com.example.demo.chocolate.Order;
import com.example.demo.chocolate.Chocolate;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class OrderService {
    private final Map<Integer, Order> orders = new HashMap<>();

    public Order placeOrder(int orderId, Customer customer, List<Chocolate> chocolates) {
        Order order = new Order(orderId, customer, chocolates);
        orders.put(orderId, order);
        return order;
    }

    public Optional<Order> getOrderById(int orderId) {
        return Optional.ofNullable(orders.get(orderId));
    }

    public List<Order> getAllOrders() {
        return new ArrayList<>(orders.values());
    }

    public boolean cancelOrder(int orderId) {
        return orders.remove(orderId) != null;
    }
}
