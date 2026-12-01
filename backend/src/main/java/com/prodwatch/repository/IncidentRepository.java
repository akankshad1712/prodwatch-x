package com.prodwatch.repository;

import com.prodwatch.domain.Incident;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface IncidentRepository extends JpaRepository<Incident, UUID> {
    long countByStatus(String status);
    long countBySeverityAndStatusNot(String severity, String status);
}
