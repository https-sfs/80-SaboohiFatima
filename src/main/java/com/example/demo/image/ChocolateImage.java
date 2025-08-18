package com.example.demo.image;

import java.util.HashMap;
import java.util.Map;

public class ChocolateImage {

    private static final Map<String, String> chocolateImages = new HashMap<>();

    static {
        chocolateImages.put("Dairy Milk", "/images/dairymilk.png");
        chocolateImages.put("KitKat", "/images/kitkat.png");
        chocolateImages.put("Perk", "/images/perk.png");
    }

    public static String getImage(String chocolateName) {
        return chocolateImages.getOrDefault(chocolateName, "/images/default.png");
    }
}
