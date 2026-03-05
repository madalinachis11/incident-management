package com.example.incident_management.repository;

import com.example.incident_management.enums.ResourceAvailability;
import com.example.incident_management.model.Resource;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResourceRepository extends JpaRepository<Resource, Long> {
    long countByAvailability(ResourceAvailability availability);
}
