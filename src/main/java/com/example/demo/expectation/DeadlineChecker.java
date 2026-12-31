package com.example.demo.expectation;

import java.time.Instant;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@EnableScheduling
public class DeadlineChecker {

    private static final Logger log = LoggerFactory.getLogger(DeadlineChecker.class);
    private final ExpectationRepository repository;

    public DeadlineChecker(ExpectationRepository repository) {
        this.repository = repository;
    }

    @Scheduled(fixedDelay = 5000) // every 5 seconds
    @Transactional
    public void check() {
        repository.findByStatusAndDeadlineBefore(Expectation.Status.PENDING, Instant.now())
                .forEach(e -> {
                    e.miss();
                    log.warn("MISSED: {} for order {}", e.getExpectedEvent(), e.getOrderId());
                });
    }
}