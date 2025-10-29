package com.example.farmer.controller;

import com.example.farmer.entity.Farmer;
import com.example.farmer.repository.FarmerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/test")
public class TestController {
    
    @Autowired
    private FarmerRepository farmerRepository;
    
    @GetMapping("/db")
    public String testDatabase() {
        Farmer farmer = new Farmer("Test Farmer", "test@example.com");
        farmerRepository.save(farmer);
        return "Database connection successful! Farmer saved with ID: " + farmer.getId();
    }
    
    @GetMapping("/farmers")
    public List<Farmer> getAllFarmers() {
        return farmerRepository.findAll();
    }
}