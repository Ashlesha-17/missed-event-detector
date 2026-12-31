package com.example.demo.rule;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "rules")
public class Rule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String name;

    @NotBlank
    private String startEvent;

    @NotBlank
    private String expectedEvent;

    @Positive
    private int timeoutSeconds;

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getStartEvent() { return startEvent; }
    public String getExpectedEvent() { return expectedEvent; }
    public int getTimeoutSeconds() { return timeoutSeconds; }
}