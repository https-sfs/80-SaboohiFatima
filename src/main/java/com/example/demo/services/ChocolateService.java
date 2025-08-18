package com.example.demo.services;

import com.example.demo.chocolate.Chocolate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ChocolateService {

    private List<Chocolate> chocolates = new ArrayList<>();

    // Add chocolate
    public Chocolate addChocolate(Chocolate chocolate) {
        chocolates.add(chocolate);
        return chocolate;
    }

    // Get all chocolates
    public List<Chocolate> getAllChocolates() {
        return chocolates;
    }

    // Update chocolate
    public Chocolate updateChocolate(int id, Chocolate newChoco) {
        for (Chocolate choco : chocolates) {
            if (choco.getId() == id) {
                // ✅ Check nulls to avoid errors
                if (newChoco.getName() != null) {
                    choco.setName(newChoco.getName());
                }
                if (newChoco.getPrice() != 0) {
                    choco.setPrice(newChoco.getPrice());
                }
            }
        }
        return newChoco;
    }

        public boolean deleteChocolate(int id) {
        return chocolates.contains(id);
    }
}