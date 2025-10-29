package com.example.farmer.config;

import com.example.farmer.entity.User;
import com.example.farmer.entity.Asset;
import com.example.farmer.service.UserService;
import com.example.farmer.service.AssetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserService userService;

    @Autowired
    private AssetService assetService;

    @Override
    public void run(String... args) throws Exception {
        // Create admin user if not exists
        if (!userService.existsByUsername("admin")) {
            User admin = new User("admin", "admin@farmer.coop", "admin123", "Administrator", User.Role.ADMIN);
            userService.registerUser(admin);
        }

        // Create sample member if not exists
        if (!userService.existsByUsername("john")) {
            User member = new User("john", "john@farmer.coop", "member123", "John Doe", User.Role.MEMBER);
            userService.registerUser(member);
        }

        // Create sample assets if none exist
        if (assetService.getAllAssets().isEmpty()) {
            Asset tractor = new Asset("Tractor", "John Deere 5055E", Asset.AssetType.VEHICLE);
            Asset plow = new Asset("Plow", "3-bottom moldboard plow", Asset.AssetType.TOOL);
            Asset harvester = new Asset("Harvester", "Combine harvester", Asset.AssetType.EQUIPMENT);
            Asset warehouse = new Asset("Storage Warehouse", "Grain storage facility", Asset.AssetType.FACILITY);

            assetService.save(tractor);
            assetService.save(plow);
            assetService.save(harvester);
            assetService.save(warehouse);
        }
    }
}