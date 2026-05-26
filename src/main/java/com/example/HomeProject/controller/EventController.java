package com.example.HomeProject.controller;


import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.HomeProject.entity.EventEntity;
import com.example.HomeProject.service.EventService;

import ch.qos.logback.classic.Logger;

import java.math.BigDecimal;
import java.util.List;

@RestController
public class EventController {

    private static final Logger log = (Logger) LoggerFactory.getLogger(EventController.class);

    private final EventService service;

    public EventController(EventService service) {
        this.service = service;
    }

    @PostMapping("/events")
    public ResponseEntity<EventEntity> createEvent(@RequestBody EventEntity event) {
        log.info("API CALL: Create Event");

        EventEntity response = service.createEvent(event);

        log.info("Event processed successfully: {}", response.getEventId());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/events/{id}")
    public ResponseEntity<EventEntity> getEvent(@PathVariable String id) {
        log.info("API CALL: Get Event by ID {}", id);

        return ResponseEntity.ok(service.getEvent(id));
    }

    @GetMapping("/events")
    public ResponseEntity<List<EventEntity>> getEvents(
            @RequestParam String account) {

        log.info("API CALL: Get Events for account {}", account);

        return ResponseEntity.ok(service.getEventsByAccount(account));
    }

    @GetMapping("/accounts/{accountId}/balance")
    public ResponseEntity<BalanceResponse> getBalance(@PathVariable String accountId) {

        log.info("API CALL: Get Balance for account {}", accountId);

        BigDecimal balance = service.getBalance(accountId);

        return ResponseEntity.ok(new BalanceResponse(accountId, balance));
    }

    record BalanceResponse(String accountId, BigDecimal balance) {}
}