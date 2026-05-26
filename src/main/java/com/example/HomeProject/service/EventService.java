package com.example.HomeProject.service;


import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.HomeProject.entity.EventEntity;
import com.example.HomeProject.repository.EventRepository;

import ch.qos.logback.classic.Logger;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

@Service
public class EventService {

    private static final Logger log = (Logger) LoggerFactory.getLogger(EventService.class);

    private final EventRepository repository;

    public EventService(EventRepository repository) {
        this.repository = repository;
    }

    public EventEntity createEvent(EventEntity event) {
        log.info("Received request to create event: {}", event.getEventId());

        validate(event);

        return repository.findById(event.getEventId())
                .map(existing -> {
                    log.warn("Duplicate event detected: {}", event.getEventId());
                    return existing;
                })
                .orElseGet(() -> {
                    log.info("Saving new event: {}", event.getEventId());
                    return repository.save(event);
                });
    }

    public EventEntity getEvent(String id) {
        log.info("Fetching event by ID: {}", id);

        return repository.findById(id)
                .orElseThrow(() -> {
                    log.error("Event not found: {}", id);
                    return new RuntimeException("Event not found");
                });
    }

    public List<EventEntity> getEventsByAccount(String accountId) {
        log.info("Fetching events for account: {}", accountId);

        List<EventEntity> sorted = repository.findByAccountId(accountId)
                .stream()
                .sorted(Comparator.comparing(EventEntity::getEventTimestamp))
                .toList();

        log.info("Found {} events for account {}", sorted.size(), accountId);

        return sorted;
    }

    public BigDecimal getBalance(String accountId) {
        log.info("Calculating balance for account: {}", accountId);

        BigDecimal balance = repository.findByAccountId(accountId)
                .stream()
                .map(e -> e.getType().equalsIgnoreCase("CREDIT")
                        ? e.getAmount()
                        : e.getAmount().negate())
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        log.info("Computed balance for account {} = {}", accountId, balance);

        return balance;
    }

    private void validate(EventEntity e) {
        if (e.getEventId() == null || e.getEventId().isBlank()) {
            log.error("Validation failed: eventId missing");
            throw new IllegalArgumentException("Missing required fields");
        }

        if (!e.getType().equalsIgnoreCase("CREDIT") &&
            !e.getType().equalsIgnoreCase("DEBIT")) {
            log.error("Invalid event type: {}", e.getType());
            throw new IllegalArgumentException("Invalid event type");
        }

        if (e.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            log.error("Invalid amount: {}", e.getAmount());
            throw new IllegalArgumentException("Amount must be > 0");
        }
    }
}