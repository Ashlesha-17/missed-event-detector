package com.example.demo;

import static org.mockito.Mockito.*;

import com.example.demo.event.Event;
import com.example.demo.expectation.ExpectationRepository;
import com.example.demo.expectation.ExpectationService;
import com.example.demo.rule.Rule;
import com.example.demo.rule.RuleRepository;
import java.util.List;
import org.junit.jupiter.api.Test;

class ExpectationServiceTest {

    @Test
    void duplicateEventIsNotTrackedTwice() {
        var expectations = mock(ExpectationRepository.class);
        var rules = mock(RuleRepository.class);
        var rule = mock(Rule.class);
        when(rule.getId()).thenReturn(1L);
        when(rule.getStartEvent()).thenReturn("ORDER_PAID");
        when(rules.findAll()).thenReturn(List.of(rule));
        when(expectations.existsByRuleIdAndOrderId(1L, "101")).thenReturn(true);

        new ExpectationService(expectations, rules).handle(new Event("ORDER_PAID", "101"));

        verify(expectations, never()).save(any());
    }
}