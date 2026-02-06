package com.insurance.customer_service.repository;

import com.insurance.customer_service.entity.CustomerDependent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DependentRepository
        extends JpaRepository<CustomerDependent, Long> {

    int countByCustomerId(Long customerId);

    List<CustomerDependent> findByCustomerId(Long customerId);
}
