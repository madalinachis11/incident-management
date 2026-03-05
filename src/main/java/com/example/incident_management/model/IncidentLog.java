package com.example.incident_management.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "incident_logs")
public class IncidentLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private Incident issue;

    @Column(nullable = false, length = 1000)
    private String message;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    protected IncidentLog() {}

    public IncidentLog(Incident issue, String message, LocalDateTime createdAt) {
        this.issue = issue;
        this.message = message;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public Incident getIssue() { return issue; }
    public String getMessage() { return message; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
