package com.prodwatch.controller;

import com.prodwatch.service.DiagnosticService;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/diagnostics")
@CrossOrigin(origins={"http://localhost:3000"})
public class DiagnosticController {
    private final DiagnosticService service;
    public DiagnosticController(DiagnosticService service){this.service=service;}
    @GetMapping public Object catalogue(){return service.catalogue();}
    @PostMapping("/{key}/run") public Object run(@PathVariable String key){return service.run(key);}
}
