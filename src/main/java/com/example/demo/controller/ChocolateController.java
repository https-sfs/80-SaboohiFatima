package com.example.demo.controller;

import com.example.demo.chocolate.Chocolate;
import com.example.demo.services.ChocolateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chocolates")
public class ChocolateController {

    @Autowired
    private ChocolateService chocolateService;

    // POST: Add chocolate
    @PostMapping
    public Chocolate addChocolate(@RequestBody Chocolate chocolate) {
        return chocolateService.addChocolate(chocolate);
    }

    // GET: All chocolates
    @GetMapping
    public List<Chocolate> getAllChocolates() {
        return chocolateService.getAllChocolates();
    }

    // PUT: Update chocolate
    @PutMapping("/{id}")
    public Chocolate updateChocolate(@PathVariable int id, @RequestBody Chocolate chocolate) {
        return chocolateService.updateChocolate(id, chocolate);
    }

    // DELETE: Delete chocolate
    @DeleteMapping("/{id}")
    public String deleteChocolate(@PathVariable int id) {
        boolean removed = chocolateService.deleteChocolate(id);
        if (removed) {
            return "Chocolate with id " + id + " deleted successfully!";
        } else {
            return "Chocolate with id " + id + " not found!";
        }
    }
}
