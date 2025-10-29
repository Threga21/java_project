package com.example.farmer.controller;

import com.example.farmer.entity.User;
import com.example.farmer.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
//import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/profile")
public class ProfileController {

    @Autowired
    private UserService userService;

    @GetMapping
    public String showProfile(Authentication authentication, Model model) {
        User user = userService.findByUsername(authentication.getName()).orElse(null);
        model.addAttribute("user", user);
        return "profile/view";
    }

    @GetMapping("/edit")
    public String showEditForm(Authentication authentication, Model model) {
        User user = userService.findByUsername(authentication.getName()).orElse(null);
        model.addAttribute("user", user);
        return "profile/edit";
    }

    @PostMapping("/edit")
    public String updateProfile(@RequestParam String fullName, 
                              @RequestParam String email,
                              @RequestParam(required = false) String phone,
                              Authentication authentication, Model model) {
        
        User currentUser = userService.findByUsername(authentication.getName()).orElse(null);
        if (currentUser != null) {
            // Check if email is already taken by another user
            if (userService.existsByEmail(email) && !currentUser.getEmail().equals(email)) {
                model.addAttribute("error", "Email already exists");
                model.addAttribute("user", currentUser);
                return "profile/edit";
            }
            
            currentUser.setFullName(fullName);
            currentUser.setEmail(email);
            currentUser.setPhone(phone);
            userService.save(currentUser);
        }
        
        return "redirect:/profile?updated";
    }
}