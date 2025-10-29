package com.example.farmer.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "contributions")
public class Contribution {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @NotNull
    @Enumerated(EnumType.STRING)
    private ContributionType type;

    @Positive
    private BigDecimal amount;

    private String description;

    @Column(name = "contribution_date")
    private LocalDateTime contributionDate = LocalDateTime.now();

    public enum ContributionType {
        FINANCIAL, RESOURCE, LABOR
    }

    // Constructors
    public Contribution() {}

    public Contribution(User user, ContributionType type, BigDecimal amount, String description) {
        this.user = user;
        this.type = type;
        this.amount = amount;
        this.description = description;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public ContributionType getType() { return type; }
    public void setType(ContributionType type) { this.type = type; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDateTime getContributionDate() { return contributionDate; }
    public void setContributionDate(LocalDateTime contributionDate) { this.contributionDate = contributionDate; }
}