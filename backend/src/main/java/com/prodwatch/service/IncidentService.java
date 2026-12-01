package com.prodwatch.service;

import com.prodwatch.domain.*;
import com.prodwatch.dto.*;
import com.prodwatch.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;

@Service
public class IncidentService {
    private final IncidentRepository incidents;
    private final AuditEventRepository audit;
    public IncidentService(IncidentRepository incidents, AuditEventRepository audit) {
        this.incidents=incidents; this.audit=audit;
    }
    public List<Incident> list(){ return incidents.findAll(); }
    public Incident get(UUID id){ return incidents.findById(id).orElseThrow(() -> new NoSuchElementException("Incident not found: "+id)); }
    @Transactional public Incident create(CreateIncidentRequest r) {
        Incident i=new Incident(); i.setTitle(r.title()); i.setService(r.service());
        i.setSeverity(r.severity()==null?"P3":r.severity()); i.setStatus("OPEN");
        i.setOwner(r.owner()); i.setDescription(r.description());
        Incident saved=incidents.save(i);
        audit.save(new AuditEvent(saved.getId(),"INCIDENT_CREATED","Incident created by API; owner="+saved.getOwner()));
        return saved;
    }
    @Transactional public Incident updateStatus(UUID id, StatusUpdateRequest r) {
        Incident i=get(id); String next=r.status().toUpperCase(Locale.ROOT);
        Set<String> allowed=Set.of("OPEN","ACKNOWLEDGED","IN_PROGRESS","RESOLVED");
        if(!allowed.contains(next)) throw new IllegalArgumentException("Unsupported status");
        Map<String,Set<String>> transitions=Map.of(
            "OPEN",Set.of("ACKNOWLEDGED","IN_PROGRESS"),
            "ACKNOWLEDGED",Set.of("IN_PROGRESS","RESOLVED"),
            "IN_PROGRESS",Set.of("ACKNOWLEDGED","RESOLVED"),
            "RESOLVED",Set.of("OPEN")
        );
        if(!transitions.get(i.getStatus()).contains(next))
            throw new IllegalStateException("Invalid transition: "+i.getStatus()+" -> "+next);
        String previous=i.getStatus(); i.setStatus(next);
        Incident saved=incidents.save(i);
        audit.save(new AuditEvent(id,"STATUS_CHANGED",previous+" -> "+next+" | "+r.note()));
        return saved;
    }
    public List<AuditEvent> audit(){return audit.findTop100ByOrderByCreatedAtDesc();}
    public List<AuditEvent> auditFor(UUID id){get(id); return audit.findByIncidentIdOrderByCreatedAtDesc(id);}
    public Map<String,Object> summary(){
        return Map.of("totalIncidents",incidents.count(),"openIncidents",incidents.countByStatus("OPEN"),
            "criticalIncidents",incidents.countBySeverityAndStatusNot("P1","RESOLVED"),
            "inProgressIncidents",incidents.countByStatus("IN_PROGRESS"));
    }
}
