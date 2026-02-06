package com.insurance.customer_service.repository;

import com.insurance.customer_service.entity.FinancialProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FinancialProfileRepository
        extends JpaRepository<FinancialProfile, Long> {
    Optional<FinancialProfile> findByCustomerId(Long customerId);
}
