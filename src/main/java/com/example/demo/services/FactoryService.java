package com.example.demo.services;

import com.example.demo.chocolate.Chocolate;
import com.example.demo.chocolate.ChocolateType;
import com.example.demo.image.ChocolateImage;
import org.springframework.stereotype.Service;

@Service
public class FactoryService {

    public Chocolate produce(int id, String name, double price, ChocolateType type) {
        String imagePath = ChocolateImage.getImage(name); // fetch image path
        return new Chocolate(id, name, price, type, imagePath);
    }
}
