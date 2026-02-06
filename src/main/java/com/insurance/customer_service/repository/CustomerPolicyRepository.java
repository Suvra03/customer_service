package com.insurance.customer_service.repository;

import com.insurance.customer_service.entity.CustomerPolicy;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CustomerPolicyRepository
        extends JpaRepository<CustomerPolicy, Long> {
    List<CustomerPolicy> findByCustomerId(Long customerId);
}