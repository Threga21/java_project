package com.example.farmer.api;

import com.example.farmer.entity.Contribution;
import com.example.farmer.service.ContributionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/contributions")
public class ContributionApiController {

    @Autowired
    private ContributionService contributionService;

    @GetMapping
    public List<Contribution> getAllContributions() {
        return contributionService.getAllContributions();
    }

    @PostMapping
    public Contribution createContribution(@RequestBody Contribution contribution) {
        return contributionService.save(contribution);
    }

    @GetMapping("/total")
    public BigDecimal getTotalContributions() {
        return contributionService.getTotalContributions();
    }
}