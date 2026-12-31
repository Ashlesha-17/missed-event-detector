package com.example.demo.expectation;

import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/expectations")
public class ExpectationController {

    private final ExpectationRepository repository;

    public ExpectationController(ExpectationRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Expectation> list() {
        return repository.findAll();
    }
}