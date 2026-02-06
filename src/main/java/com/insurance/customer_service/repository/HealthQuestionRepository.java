package com.insurance.customer_service.repository;

import com.insurance.customer_service.entity.HealthQuestion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface HealthQuestionRepository extends JpaRepository<HealthQuestion, Long> {

    List<HealthQuestion> findByIsActiveTrue();

    Optional<HealthQuestion> findByQuestionCode(String questionCode);
}