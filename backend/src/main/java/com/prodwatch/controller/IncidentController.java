package com.prodwatch.controller;

import com.prodwatch.domain.Incident;
import com.prodwatch.dto.*;
import com.prodwatch.service.IncidentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins={"http://localhost:3000"})
public class IncidentController {
    private final IncidentService service;
    public IncidentController(IncidentService service){this.service=service;}
    @GetMapping("/incidents") public List<Incident> list(){return service.list();}
    @GetMapping("/incidents/{id}") public Incident get(@PathVariable UUID id){return service.get(id);}
    @PostMapping("/incidents") public Incident create(@Valid @RequestBody CreateIncidentRequest request){return service.create(request);}
    @PatchMapping("/incidents/{id}/status") public Incident status(@PathVariable UUID id,@Valid @RequestBody StatusUpdateRequest request){return service.updateStatus(id,request);}
    @GetMapping("/incidents/{id}/audit") public Object audit(@PathVariable UUID id){return service.auditFor(id);}
    @GetMapping("/audit") public Object audit(){return service.audit();}
    @GetMapping("/dashboard/summary") public Map<String,Object> summary(){return service.summary();}
}
