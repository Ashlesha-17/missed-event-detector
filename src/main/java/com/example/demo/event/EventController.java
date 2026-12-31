package com.example.demo.event;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.json.JsonMapper;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final KafkaTemplate<String, String> kafka;
    private final JsonMapper json;

    public EventController(KafkaTemplate<String, String> kafka, JsonMapper json) {
        this.kafka = kafka;
        this.json = json;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public void send(@Valid @RequestBody Event event) {
        // Same orderId goes to the same partition, which keeps its events in order
        kafka.send("events", event.orderId(), json.writeValueAsString(event)).join();
    }
}