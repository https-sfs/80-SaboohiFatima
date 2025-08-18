package com.example.demo.chocolate;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Inventory {
    private final List<Chocolate> stock = new ArrayList<>();

    public void addChocolate(Chocolate chocolate) {
        stock.add(chocolate);
    }

    public List<Chocolate> getStock() {
        return stock;
    }

    public Optional<Chocolate> findById(int id) {
        Optional<Chocolate> first = stock.stream().filter(chocolate -> false).findFirst();
        return first;
    }

    public boolean removeById(int id) {
        boolean b = stock.removeIf(chocolate -> false);
        return b;
    }

        public void clear() {
    }
}

