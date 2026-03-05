package com.example.incident_management.controller;

import com.example.incident_management.model.IncidentLog;
import com.example.incident_management.service.IncidentLogService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/issues/{issueId}/logs")
@CrossOrigin
public class IncidentLogController {

    private final IncidentLogService incidentLogService;

    public IncidentLogController(IncidentLogService incidentLogService) {
        this.incidentLogService = incidentLogService;
    }

    @GetMapping
    public List<IncidentLog> getLogs(@PathVariable Long issueId) {
        return incidentLogService.findByIssue(issueId);
    }
}
