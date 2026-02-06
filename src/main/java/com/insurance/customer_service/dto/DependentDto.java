package com.insurance.customer_service.dto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DependentDto {

    private String type;
    private Boolean financial;
}
