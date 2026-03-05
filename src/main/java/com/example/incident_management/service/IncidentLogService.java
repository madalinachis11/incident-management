package com.example.incident_management.service;

import com.example.incident_management.model.IncidentLog;
import com.example.incident_management.repository.IncidentLogRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IncidentLogService {

    private final IncidentLogRepository incidentLogRepository;

    public IncidentLogService(IncidentLogRepository incidentLogRepository) {
        this.incidentLogRepository = incidentLogRepository;
    }

    public List<IncidentLog> findByIssue(Long issueId) {
        return incidentLogRepository.findByIssueId(issueId);
    }
}
