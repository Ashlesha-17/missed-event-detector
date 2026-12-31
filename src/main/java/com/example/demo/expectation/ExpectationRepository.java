package com.example.demo.expectation;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpectationRepository extends JpaRepository<Expectation, Long> {
    boolean existsByRuleIdAndOrderId(Long ruleId, String orderId);

    List<Expectation> findByOrderIdAndExpectedEventAndStatus(
            String orderId, String expectedEvent, Expectation.Status status);

    List<Expectation> findByStatusAndDeadlineBefore(
        Expectation.Status status, java.time.Instant time);
}