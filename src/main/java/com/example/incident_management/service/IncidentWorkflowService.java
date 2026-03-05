package com.example.incident_management.service;

import com.example.incident_management.enums.ResourceAvailability;
import com.example.incident_management.model.Incident;
import com.example.incident_management.model.User;
import com.example.incident_management.repository.IncidentRepository;
import com.example.incident_management.repository.ResourceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class IncidentWorkflowService {

    private final IncidentRepository incidentRepository;
    private final ResourceRepository resourceRepository;


    public IncidentWorkflowService(IncidentRepository incidentRepository, ResourceRepository resourceRepository) {
        this.incidentRepository = incidentRepository;
        this.resourceRepository = resourceRepository;
    }

    public Incident acknowledge(Long id, User manager) {
        Incident incident = incidentRepository.findById(id).orElseThrow();
        incident.acknowledge(manager);
        markResourceBusyFromTitle(incident.getTitle());
        return incident;
    }

    public Incident assign(Long id, User assignee) {
        Incident incident = incidentRepository.findById(id).orElseThrow();
        incident.assignTo(assignee);
        return incident;
    }

    public Incident resolve(Long id) {
        Incident incident = incidentRepository.findById(id).orElseThrow();
        incident.resolve();
        markResourceAvailableFromTitle(incident.getTitle());
        return incident;
    }

    public Incident close(Long id) {
        Incident incident = incidentRepository.findById(id).orElseThrow();
        incident.close();
        return incident;
    }

    private void markResourceBusyFromTitle(String title) {
        resourceRepository.findAll().stream()
                .filter(r ->
                        title != null &&
                                title.toLowerCase().contains(
                                        r.getName().toLowerCase()
                                )
                )
                .findFirst()
                .ifPresent(r -> {
                    r.setAvailability(ResourceAvailability.BUSY);
                    resourceRepository.save(r);
                });
    }

    private void markResourceAvailableFromTitle(String title) {
        resourceRepository.findAll().stream()
                .filter(r ->
                        title != null &&
                                title.toLowerCase().contains(
                                        r.getName().toLowerCase()
                                )
                )
                .findFirst()
                .ifPresent(r -> {
                    r.setAvailability(ResourceAvailability.AVAILABLE);
                    resourceRepository.save(r);
                });
    }

}
