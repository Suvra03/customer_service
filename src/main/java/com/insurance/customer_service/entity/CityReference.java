package com.insurance.customer_service.entity;

import com.insurance.customer_service.enums.CityTier;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "city_reference")
@Getter
@Setter
public class CityReference {

    @Id
    @Column(name = "city_name")
    private String cityName;

    @Enumerated(EnumType.STRING)
    private CityTier cityTier;
}
