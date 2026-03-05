package com.example.incident_management.repository;

import com.example.incident_management.enums.IncidentStatus;
import com.example.incident_management.model.Incident;
import com.example.incident_management.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface IncidentRepository extends JpaRepository<Incident, Long> {

    List<Incident> findByReporter(User reporter);

    List<Incident> findByAssignee(User assignee);

    long countByStatusNot(IncidentStatus status);

    List<Incident> findByReporterOrAssignee(User user, User user1);

    long countByStatus(IncidentStatus status);

    long countByStatusNotIn(List<IncidentStatus> resolved);

    long countByAssigneeIsNotNullAndStatusNot(IncidentStatus closed);
}
