package com.example.demo.expectation;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "expectations",
       uniqueConstraints = @UniqueConstraint(columnNames = {"ruleId", "orderId"}))
public class Expectation {

    public enum Status { PENDING, COMPLETED, MISSED }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long ruleId;
    private String orderId;
    private String expectedEvent;
    private Instant deadline;

    @Enumerated(EnumType.STRING)
    private Status status = Status.PENDING;

    protected Expectation() {}

    public Expectation(Long ruleId, String orderId, String expectedEvent, Instant deadline) {
        this.ruleId = ruleId;
        this.orderId = orderId;
        this.expectedEvent = expectedEvent;
        this.deadline = deadline;
    }

    public void complete() { status = Status.COMPLETED; }

    public void miss() { status = Status.MISSED; }

    public Long getId() { return id; }
    public Long getRuleId() { return ruleId; }
    public String getOrderId() { return orderId; }
    public String getExpectedEvent() { return expectedEvent; }
    public Instant getDeadline() { return deadline; }
    public Status getStatus() { return status; }
}