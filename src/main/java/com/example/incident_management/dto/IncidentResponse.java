package com.example.incident_management.dto;

import com.example.incident_management.enums.*;
import java.time.LocalDateTime;

public class IncidentResponse {

    public Long id;
    public String title;
    public String description;
    public IncidentStatus status;
    public Priority priority;
    public Severity severity;

    public String reporterEmail;
    public String assigneeEmail;

    public LocalDateTime createdAt;
}
