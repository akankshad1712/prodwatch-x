package com.prodwatch.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/runbooks")
@CrossOrigin(origins={"http://localhost:3000"})
public class RunbookController {
    @GetMapping public Object list(){
        return List.of(
          Map.of("id","RB-001","title","Payment API elevated failure rate","severity","P1","steps",List.of("Confirm alert and incident window","Check API health and recent error logs","Run failed-payments diagnostic","Compare failure rate with baseline","Escalate to payment service owner","Record evidence and resolution")),
          Map.of("id","RB-002","title","Duplicate transaction reference","severity","P2","steps",List.of("Confirm affected transaction references","Run duplicate-transactions diagnostic","Check idempotency handling with service owner","Do not delete or modify financial records directly","Record investigation and escalate for approved correction")),
          Map.of("id","RB-003","title","Database connection saturation","severity","P2","steps",List.of("Check application health endpoint","Review connection pool metrics and database availability","Correlate timestamps with application errors","Escalate capacity or leak suspicion to DBA","Document recovery evidence"))
        );
    }
}
