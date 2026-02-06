package com.insurance.customer_service.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerProfileResponseDto {

    private CustomerProfileDto customerProfile;
}
