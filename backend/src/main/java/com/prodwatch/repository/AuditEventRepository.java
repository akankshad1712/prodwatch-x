package com.prodwatch.repository;

import com.prodwatch.domain.AuditEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface AuditEventRepository extends JpaRepository<AuditEvent, UUID> {
    List<AuditEvent> findTop100ByOrderByCreatedAtDesc();
    List<AuditEvent> findByIncidentIdOrderByCreatedAtDesc(UUID incidentId);
}
