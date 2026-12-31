package com.example.demo.event;

import com.example.demo.expectation.ExpectationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;

@Component
public class EventConsumer {

    private static final Logger log = LoggerFactory.getLogger(EventConsumer.class);
    private final JsonMapper json;
    private final ExpectationService service;

    public EventConsumer(JsonMapper json, ExpectationService service) {
        this.json = json;
        this.service = service;
    }

    @KafkaListener(topics = "events")
    public void consume(String message) {
        Event event = json.readValue(message, Event.class);
        log.info("Received {} for order {}", event.type(), event.orderId());
        service.handle(event);
    }
}