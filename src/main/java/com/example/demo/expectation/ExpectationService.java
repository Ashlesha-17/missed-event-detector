package com.example.demo.expectation;

import com.example.demo.event.Event;
import com.example.demo.rule.RuleRepository;
import java.time.Instant;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ExpectationService {

    private final ExpectationRepository expectations;
    private final RuleRepository rules;

    public ExpectationService(ExpectationRepository expectations, RuleRepository rules) {
        this.expectations = expectations;
        this.rules = rules;
    }

    @Transactional
    public void handle(Event event) {
        Instant now = Instant.now();

        // Close anything that was waiting for this event and is still on time
        expectations.findByOrderIdAndExpectedEventAndStatus(
                        event.orderId(), event.type(), Expectation.Status.PENDING)
                .stream()
                .filter(e -> e.getDeadline().isAfter(now))
                .forEach(Expectation::complete);

        // Start waiting if this event triggers a rule
        rules.findAll().stream()
                .filter(r -> r.getStartEvent().equals(event.type()))
                .filter(r -> !expectations.existsByRuleIdAndOrderId(r.getId(), event.orderId()))
                .forEach(r -> expectations.save(new Expectation(
                        r.getId(), event.orderId(), r.getExpectedEvent(),
                        now.plusSeconds(r.getTimeoutSeconds()))));
    }
}