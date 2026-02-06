package com.insurance.customer_service.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "financial_profiles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FinancialProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long financialProfileId;

    @Column(name = "customer_id", nullable = false)
    private Long customerId;

    private BigDecimal income;
    private BigDecimal expenses;
}