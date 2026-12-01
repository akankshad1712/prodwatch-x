package com.prodwatch.domain;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "audit_events", indexes = @Index(name="idx_audit_created_at", columnList="createdAt"))
public class AuditEvent {
    @Id @GeneratedValue(strategy = GenerationType.UUID) private UUID id;
    private UUID incidentId;
    @Column(nullable=false, length=80) private String eventType;
    @Column(nullable=false, length=2000) private String details;
    @Column(nullable=false) private Instant createdAt;
    protected AuditEvent() {}
    public AuditEvent(UUID incidentId, String eventType, String details) {
        this.incidentId=incidentId; this.eventType=eventType; this.details=details; this.createdAt=Instant.now();
    }
    public UUID getId(){return id;} public UUID getIncidentId(){return incidentId;}
    public String getEventType(){return eventType;} public String getDetails(){return details;}
    public Instant getCreatedAt(){return createdAt;}
}
