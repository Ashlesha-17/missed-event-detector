package com.example.demo.rule;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rules")
public class RuleController {

    private final RuleRepository repository;

    public RuleController(RuleRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Rule create(@Valid @RequestBody Rule rule) {
        return repository.save(rule);
    }

    @GetMapping
    public List<Rule> list() {
        return repository.findAll();
    }
}