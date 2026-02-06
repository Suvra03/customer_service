package com.insurance.customer_service.service;

import com.insurance.customer_service.dto.CustomerProfileDto;
import com.insurance.customer_service.dto.CustomerProfileResponseDto;
import com.insurance.customer_service.entity.Customer;
import com.insurance.customer_service.exception.ResourceNotFoundException;
import com.insurance.customer_service.repository.CustomerRepository;
import com.insurance.customer_service.repository.DependentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final DependentRepository dependentRepository;

    public CustomerProfileResponseDto getCustomerProfile(Long customerId) {

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        int dependentCount = dependentRepository.countByCustomerId(customerId);

        CustomerProfileDto profileDto = CustomerProfileDto.builder()
                .customerName(customer.getName())
                .email(customer.getEmail())
                .age(calculateAge(customer.getDateOfBirth()))
                .gender(customer.getGender())
                .maritalStatus(customer.getMaritalStatus())
                .occupation(customer.getOccupation())
                .customerCity(customer.getCity())
                .numberOfDependents(dependentCount)
                .build();

        return CustomerProfileResponseDto.builder()
                .customerProfile(profileDto)
                .build();
    }

    private int calculateAge(LocalDate dob) {
        if (dob == null) return 0;
        return Period.between(dob, LocalDate.now()).getYears();
    }
}
