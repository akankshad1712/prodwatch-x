package com.prodwatch.domain;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "incidents", indexes = {
    @Index(name = "idx_incident_status_severity", columnList = "status,severity"),
    @Index(name = "idx_incident_created_at", columnList = "createdAt")
})
public class Incident {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(nullable = false, length = 180) private String title;
    @Column(nullable = false, length = 80) private String service;
    @Column(nullable = false, length = 4) private String severity;
    @Column(nullable = false, length = 24) private String status;
    @Column(nullable = false, length = 100) private String owner;
    @Column(nullable = false, length = 2000) private String description;
    @Column(nullable = false) private Instant createdAt;
    @Column(nullable = false) private Instant updatedAt;

    @PrePersist void createTimestamps() { createdAt = Instant.now(); updatedAt = createdAt; }
    @PreUpdate void updateTimestamp() { updatedAt = Instant.now(); }

    public UUID getId(){return id;} public String getTitle(){return title;}
    public String getService(){return service;} public String getSeverity(){return severity;}
    public String getStatus(){return status;} public String getOwner(){return owner;}
    public String getDescription(){return description;} public Instant getCreatedAt(){return createdAt;}
    public Instant getUpdatedAt(){return updatedAt;}
    public void setTitle(String v){title=v;} public void setService(String v){service=v;}
    public void setSeverity(String v){severity=v;} public void setStatus(String v){status=v;}
    public void setOwner(String v){owner=v;} public void setDescription(String v){description=v;}
}
