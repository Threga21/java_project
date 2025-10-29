package com.example.farmer.controller;

import com.example.farmer.service.ContributionService;
import com.example.farmer.service.UserService;
import com.example.farmer.service.AssetService;
import com.example.farmer.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/reports")
public class ReportController {

    @Autowired
    private ContributionService contributionService;

    @Autowired
    private UserService userService;

    @Autowired
    private AssetService assetService;

    @Autowired
    private EventService eventService;

    @GetMapping
    public String showReports(Model model) {
        model.addAttribute("totalContributions", contributionService.getTotalContributions());
        model.addAttribute("totalMembers", userService.getAllUsers().size());
        model.addAttribute("totalAssets", assetService.getAllAssets().size());
        model.addAttribute("totalEvents", eventService.getAllEvents().size());
        model.addAttribute("contributions", contributionService.getAllContributions());
        return "reports/dashboard";
    }
}