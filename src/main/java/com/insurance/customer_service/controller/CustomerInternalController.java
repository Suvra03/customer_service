package com.insurance.customer_service.controller;

import com.insurance.customer_service.dto.CustomerProfileResponseDto;
import com.insurance.customer_service.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/internal/customers")
@RequiredArgsConstructor
public class CustomerInternalController {

    private final CustomerService customerService;

    @GetMapping("/{customerId}/profile")
    public CustomerProfileResponseDto getProfileInternal(
            @PathVariable Long customerId
    ) {
        return customerService.getCustomerProfile(customerId);
    }
}

