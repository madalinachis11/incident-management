package com.example.incident_management.model;

import com.example.incident_management.enums.ResourceAvailability;
import jakarta.persistence.*;

@Entity
@Table(name = "resources")
public class Resource {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ResourceAvailability availability;

    protected Resource() {}

    public Resource(String name, ResourceAvailability availability) {
        this.name = name;
        this.availability = availability;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public ResourceAvailability getAvailability() { return availability; }

    public void setName(String name) { this.name = name; }
    public void setAvailability(ResourceAvailability availability) { this.availability = availability; }
}
