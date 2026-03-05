package com.example.incident_management.dto;

import com.example.incident_management.enums.Priority;
import com.example.incident_management.enums.Severity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateIncidentRequest {

    @NotBlank
    public String title;

    @NotBlank
    public String description;

    @NotNull
    public Priority priority;

    @NotNull
    public Severity severity;
}
