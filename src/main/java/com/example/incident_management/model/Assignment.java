package com.example.incident_management.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "assignments")
public class Assignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private Incident issue;

    @ManyToOne(optional = false)
    private Resource resource;

    @Column(nullable = false)
    private LocalDateTime assignedAt;

    protected Assignment() {}

    public Assignment(Incident issue, Resource resource, LocalDateTime assignedAt) {
        this.issue = issue;
        this.resource = resource;
        this.assignedAt = assignedAt;
    }

    public Long getId() { return id; }
    public Incident getIssue() { return issue; }
    public Resource getResource() { return resource; }
    public LocalDateTime getAssignedAt() { return assignedAt; }
}
