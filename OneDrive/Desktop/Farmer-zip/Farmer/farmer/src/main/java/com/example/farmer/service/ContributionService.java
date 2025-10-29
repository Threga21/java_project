package com.example.farmer.service;

import com.example.farmer.entity.Contribution;
import com.example.farmer.entity.User;
import com.example.farmer.repository.ContributionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;

@Service
public class ContributionService {
    
    @Autowired
    private ContributionRepository contributionRepository;
    
    public Contribution save(Contribution contribution) {
        return contributionRepository.save(contribution);
    }
    
    public List<Contribution> getAllContributions() {
        return contributionRepository.findAll();
    }
    
    public List<Contribution> getContributionsByUser(User user) {
        return contributionRepository.findByUserOrderByContributionDateDesc(user);
    }
    
    public BigDecimal getTotalContributionsByUser(User user) {
        BigDecimal total = contributionRepository.getTotalContributionsByUser(user);
        return total != null ? total : BigDecimal.ZERO;
    }
    
    public BigDecimal getTotalContributions() {
        BigDecimal total = contributionRepository.getTotalContributions();
        return total != null ? total : BigDecimal.ZERO;
    }
}