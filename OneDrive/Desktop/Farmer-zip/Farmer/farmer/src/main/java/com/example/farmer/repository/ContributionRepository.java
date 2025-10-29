package com.example.farmer.repository;

import com.example.farmer.entity.Contribution;
import com.example.farmer.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ContributionRepository extends JpaRepository<Contribution, Long> {
    List<Contribution> findByUserOrderByContributionDateDesc(User user);
    
    @Query("SELECT SUM(c.amount) FROM Contribution c WHERE c.user = :user")
    BigDecimal getTotalContributionsByUser(User user);
    
    @Query("SELECT SUM(c.amount) FROM Contribution c")
    BigDecimal getTotalContributions();
}