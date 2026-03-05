package com.example.incident_management.service;

import com.example.incident_management.dto.CreateIncidentRequest;
import com.example.incident_management.model.Comment;
import com.example.incident_management.model.Incident;
import com.example.incident_management.model.User;
import com.example.incident_management.repository.CommentRepository;
import com.example.incident_management.repository.IncidentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class IncidentService {

    private final IncidentRepository incidentRepository;
    private final CommentRepository commentRepository;

    public IncidentService(IncidentRepository incidentRepository, CommentRepository commentRepository) {
        this.incidentRepository = incidentRepository;
        this.commentRepository = commentRepository;
    }

    public Incident create(CreateIncidentRequest request, User reporter) {
        Incident incident = new Incident(
                request.title,
                request.description,
                request.priority,
                request.severity,
                reporter
        );
        return incidentRepository.save(incident);
    }

    public List<Incident> getForUser(User user, boolean isManager) {
        return incidentRepository.findAll();
    }

    public Incident getById(Long id) {
        return incidentRepository.findById(id).orElseThrow();
    }

    public Optional<Incident> findById(Long id) {
        return incidentRepository.findById(id);
    }

    @Transactional
    public Comment addComment(Long incidentId, String content, User author) {
        Incident incident = incidentRepository.findById(incidentId).orElseThrow();
        Comment comment = new Comment(content, incident, author);
        incident.getComments().add(comment);
        return commentRepository.save(comment);
    }


}
