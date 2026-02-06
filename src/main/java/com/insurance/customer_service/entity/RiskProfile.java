package com.insurance.customer_service.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "risk_profiles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RiskProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long riskProfileId;

    @Column(name = "customer_id", nullable = false)
    private Long customerId;

    private Integer riskScore;

    @Column(name = "lifestyle_indicator")
    private String lifestyleIndicator;
}
