package com.example.farmer.controller;

import com.example.farmer.entity.Contribution;
import com.example.farmer.entity.User;
import com.example.farmer.service.ContributionService;
import com.example.farmer.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/contributions")
public class ContributionController {

    @Autowired
    private ContributionService contributionService;

    @Autowired
    private UserService userService;

    @GetMapping
    public String listContributions(Authentication authentication, Model model) {
        User user = userService.findByUsername(authentication.getName()).orElse(null);
        model.addAttribute("contributions", contributionService.getContributionsByUser(user));
        model.addAttribute("totalContributions", contributionService.getTotalContributionsByUser(user));
        return "contributions/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("contribution", new Contribution());
        return "contributions/add";
    }

    @PostMapping("/add")
    public String addContribution(@Valid @ModelAttribute Contribution contribution, 
                                BindingResult result, Authentication authentication) {
        if (result.hasErrors()) {
            return "contributions/add";
        }

        User user = userService.findByUsername(authentication.getName()).orElse(null);
        contribution.setUser(user);
        contributionService.save(contribution);
        return "redirect:/contributions";
    }

    @GetMapping("/all")
    public String listAllContributions(Model model) {
        model.addAttribute("contributions", contributionService.getAllContributions());
        model.addAttribute("totalContributions", contributionService.getTotalContributions());
        return "contributions/all";
    }
}