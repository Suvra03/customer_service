//package com.insurance.customer_service.controller;
//
//import com.insurance.customer_service.dto.CustomerProfileResponse;
//import com.insurance.customer_service.service.CustomerProfileService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//@RequestMapping("/api/customers")
//@RequiredArgsConstructor
//public class CustomerProfileController {
//
//    private final CustomerProfileService customerProfileService;
//
//    @GetMapping("/{customerId}/profile")
//    public CustomerProfileResponse getCustomerProfile(
//            @PathVariable Long customerId) {
//        return customerProfileService.getCustomerProfile(customerId);
//    }
//}
//
