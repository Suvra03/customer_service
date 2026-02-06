package com.insurance.customer_service.dto;

import com.insurance.customer_service.enums.Gender;
import com.insurance.customer_service.enums.MaritalStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerProfileDto {

    private String customerName;
    private String email;
    private Integer age;
    private Gender gender;
    private MaritalStatus maritalStatus;
    private String occupation;
    private String customerCity;

    private Integer numberOfDependents;
}
