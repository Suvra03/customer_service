package com.insurance.customer_service.service;

import com.insurance.customer_service.dto.CustomerProfileResponse;
import com.insurance.customer_service.dto.DependentDto;
import com.insurance.customer_service.dto.PolicyDto;
import com.insurance.customer_service.entity.Customer;
import com.insurance.customer_service.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerProfileService {

    private final CustomerRepository customerRepository;
    private final DependentRepository dependentRepository;
    private final FinancialProfileRepository financialRepository;
    private final RiskProfileRepository riskRepository;
    private final CustomerPolicyRepository policyRepository;

    public CustomerProfileResponse getCustomerProfile(Long customerId) {

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        CustomerProfileResponse response = new CustomerProfileResponse();

        response.setCustomerId(customerId);
        response.setDob(customer.getDateOfBirth());
        response.setOccupation(customer.getOccupation());
        response.setCity(customer.getCity());

        financialRepository.findByCustomerId(customerId)
                .ifPresent(fp -> {
                    response.setMonthlyIncome(fp.getIncome());
                    response.setMonthlyExpenses(fp.getExpenses());
                });

        riskRepository.findByCustomerId(customerId)
                .ifPresent(rp -> {
                    response.setRiskScore(rp.getRiskScore());
                    response.setLifestyle(rp.getLifestyleIndicator());
                });

        response.setDependents(
                dependentRepository.findByCustomerId(customerId)
                        .stream()
                        .map(d ->
                                new DependentDto(
                                        d.getDependentType().name(),
                                        d.getIsFinanciallyDependent()
                                )
                        ).toList()
        );

        response.setPolicies(
                policyRepository.findByCustomerId(customerId)
                        .stream()
                        .map(p ->
                                new PolicyDto(
                                        "HEALTH",
                                        p.getCoverageAmount()
                                )
                        ).toList()
        );

        return response;
    }
}

