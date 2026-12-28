package com.insurance.master.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(
        name = "compulsory_pricing_master",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_compulsory_policy_lawyers",
                        columnNames = {"policy_year_id", "lawyer_count"}
                )
        },
        indexes = {
                @Index(
                        name = "idx_compulsory_policy_year",
                        columnList = "policy_year_id"
                )
        }
)
@Getter
@Setter
public class CompulsoryPricing {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "policy_year_id", nullable = false)
    private PolicyYear policyYear;

    @Column(name = "lawyer_count", nullable = false)
    private Integer lawyerCount;

    @Column(name = "limit_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal limitAmount;

    @Column(name = "excess_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal excessAmount;

    @Column(name = "premium_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal premiumAmount;

    @Column(nullable = false)
    private boolean active = true;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now();
        updatedAt = Instant.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now();
    }
}
