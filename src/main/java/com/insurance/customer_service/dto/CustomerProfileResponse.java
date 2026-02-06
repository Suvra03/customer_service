package com.insurance.customer_service.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
public class CustomerProfileResponse {

    private Long customerId;
    private LocalDate dob;
    private BigDecimal monthlyIncome;
    private BigDecimal monthlyExpenses;
    private Integer riskScore;
    private String lifestyle;
    private String city;
    private String occupation;

    private List<DependentDto> dependents;
    private List<PolicyDto> policies;
}

