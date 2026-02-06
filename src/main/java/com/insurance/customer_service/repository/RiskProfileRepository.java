package com.insurance.customer_service.repository;

import com.insurance.customer_service.entity.RiskProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RiskProfileRepository
        extends JpaRepository<RiskProfile, Long> {
    Optional<RiskProfile> findByCustomerId(Long customerId);
}
