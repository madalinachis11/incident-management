package com.example.incident_management.repository;

import com.example.incident_management.model.IncidentLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IncidentLogRepository extends JpaRepository<IncidentLog, Long> {
    List<IncidentLog> findByIssueId(Long issueId);
}
