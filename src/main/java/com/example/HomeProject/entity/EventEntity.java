package com.example.HomeProject.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;

import org.hibernate.annotations.CreationTimestamp;

@Entity
@Table(name = "events")
@Data
public class EventEntity {

	@Id
	private String eventId; // Idempotency key

	private String accountId;

	private String type; // CREDIT / DEBIT

	private BigDecimal amount;

	private String currency;

	 private Instant eventTimestamp; // MUST come from request

	@CreationTimestamp
    private Instant createdAt; // optional but good desig


	@Lob
	private String metadata;

	public String getEventId() {
		return eventId;
	}

	public void setEventId(String eventId) {
		this.eventId = eventId;
	}

	public String getAccountId() {
		return accountId;
	}

	public void setAccountId(String accountId) {
		this.accountId = accountId;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public Instant getEventTimestamp() {
		return eventTimestamp;
	}

	public void setEventTimestamp(Instant eventTimestamp) {
		this.eventTimestamp = eventTimestamp;
	}

	public String getMetadata() {
		return metadata;
	}

	public void setMetadata(String metadata) {
		this.metadata = metadata;
	}

	public EventEntity(String eventId, String accountId, String type, BigDecimal amount, String currency,
			Instant eventTimestamp, String metadata) {
		super();
		this.eventId = eventId;
		this.accountId = accountId;
		this.type = type;
		this.amount = amount;
		this.currency = currency;
		this.eventTimestamp = eventTimestamp;
		this.metadata = metadata;
	}

	@Override
	public String toString() {
		return "EventEntity [eventId=" + eventId + ", accountId=" + accountId + ", type=" + type + ", amount=" + amount
				+ ", currency=" + currency + ", eventTimestamp=" + eventTimestamp + ", metadata=" + metadata + "]";
	}
	public EventEntity() {
		
	}

}