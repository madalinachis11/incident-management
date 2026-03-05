package com.example.incident_management.model;

import com.example.incident_management.enums.*;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "incidents")
public class Incident {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, length = 4000)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private IncidentStatus status;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Priority priority;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Severity severity;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private User reporter;

    @ManyToOne(fetch = FetchType.LAZY)
    private User assignee;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @Column
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "incident", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Comment> comments;

    public List<Comment> getComments() {
        return comments;
    }

    protected Incident() {}

    public Incident(
            String title,
            String description,
            Priority priority,
            Severity severity,
            User reporter
    ) {
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.severity = severity;
        this.reporter = reporter;
        this.status = IncidentStatus.OPEN;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = this.createdAt;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public IncidentStatus getStatus() { return status; }
    public Priority getPriority() { return priority; }
    public Severity getSeverity() { return severity; }
    public User getReporter() { return reporter; }
    public User getAssignee() { return assignee; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }

    public void acknowledge(User manager) {
        if (this.status != IncidentStatus.OPEN) {
            throw new IllegalStateException("Only OPEN incidents can be acknowledged");
        }
        this.status = IncidentStatus.ACKNOWLEDGED;
        this.assignee = manager;
        this.updatedAt = LocalDateTime.now();
    }

    public void assignTo(User user) {
        if (this.status != IncidentStatus.ACKNOWLEDGED) {
            throw new IllegalStateException("Incident must be ACKNOWLEDGED before assigning");
        }
        this.assignee = user;
        this.status = IncidentStatus.IN_PROGRESS;
        this.updatedAt = LocalDateTime.now();
    }

    public void resolve() {
        if (status != IncidentStatus.ACKNOWLEDGED
                && status != IncidentStatus.IN_PROGRESS) {
            throw new IllegalStateException("Cannot resolve incident");
        }
        this.status = IncidentStatus.RESOLVED;
    }

    public void close() {
        if (status != IncidentStatus.RESOLVED) {
            throw new IllegalStateException("Only resolved incidents can be closed");
        }
        this.status = IncidentStatus.CLOSED;
    }
}
