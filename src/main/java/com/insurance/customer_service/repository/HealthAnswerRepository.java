package com.insurance.customer_service.repository;

import com.insurance.customer_service.entity.HealthAnswer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HealthAnswerRepository extends JpaRepository<HealthAnswer, Long> {

    List<HealthAnswer> findByCustomerCustomerId(Long customerId);
}
