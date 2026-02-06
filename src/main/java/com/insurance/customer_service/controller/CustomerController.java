package com.insurance.customer_service.controller;

import com.insurance.customer_service.dto.CustomerProfileResponse;
import com.insurance.customer_service.dto.CustomerProfileResponseDto;
//import com.insurance.customer_service.dto.HealthAnswerRequestDto;
import com.insurance.customer_service.service.CustomerProfileService;
import com.insurance.customer_service.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;
    private final CustomerProfileService customerProfileService;

    @GetMapping("/{customerId}/profile")
    public ResponseEntity<CustomerProfileResponseDto> getProfile(
            @PathVariable Long customerId) {

        return ResponseEntity.ok(customerService.getCustomerProfile(customerId));
    }

    @GetMapping("/{customerId}/secondProfile")
    public CustomerProfileResponse getCustomerProfile(
            @PathVariable Long customerId) {
        return customerProfileService.getCustomerProfile(customerId);
    }
}