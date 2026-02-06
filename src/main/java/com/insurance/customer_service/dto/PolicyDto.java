package com.insurance.customer_service.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@AllArgsConstructor
@Getter
@Setter
public class PolicyDto {
    private String productType;
    private BigDecimal coverageAmount;
}

