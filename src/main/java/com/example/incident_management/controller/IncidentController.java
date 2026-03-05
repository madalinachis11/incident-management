package com.example.incident_management.controller;

import com.example.incident_management.dto.CreateIncidentRequest;
import com.example.incident_management.model.Comment;
import com.example.incident_management.model.Incident;
import com.example.incident_management.model.User;
import com.example.incident_management.service.IncidentService;
import com.example.incident_management.service.IncidentWorkflowService;
import com.example.incident_management.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/incidents")
@CrossOrigin
public class IncidentController {

    private final IncidentService incidentService;
    private final IncidentWorkflowService workflowService;
    private final UserService userService;

    public IncidentController(
            IncidentService incidentService,
            IncidentWorkflowService workflowService,
            UserService userService
    ) {
        this.incidentService = incidentService;
        this.workflowService = workflowService;
        this.userService = userService;
    }

    @PostMapping
    public Incident create(
            @RequestBody CreateIncidentRequest request,
            @RequestParam Long reporterId
    ) {
        User reporter = userService.getById(reporterId);
        return incidentService.create(request, reporter);
    }

    @GetMapping
    public List<Incident> getForUser(
            @RequestParam Long userId,
            @RequestParam(defaultValue = "false") boolean manager
    ) {
        User user = userService.getById(userId);
        return incidentService.getForUser(user, manager);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Incident> getById(@PathVariable Long id) {
        return incidentService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/{id}/acknowledge")
    public Incident acknowledge(
            @PathVariable Long id,
            @RequestParam Long managerId
    ) {
        User manager = userService.getById(managerId);
        return workflowService.acknowledge(id, manager);
    }

    @PostMapping("/{id}/assign")
    public Incident assign(
            @PathVariable Long id,
            @RequestParam Long assigneeId
    ) {
        User assignee = userService.getById(assigneeId);
        return workflowService.assign(id, assignee);
    }

    @PostMapping("/{id}/resolve")
    public Incident resolve(@PathVariable Long id) {
        return workflowService.resolve(id);
    }

    @PostMapping("/{id}/comments")
    public Comment addComment(
            @PathVariable Long id,
            @RequestBody String content,
            @RequestParam Long userId
    ) {
        User user = userService.getById(userId);
        return incidentService.addComment(id, content, user);
    }

    @PostMapping("/{id}/close")
    public Incident close(@PathVariable Long id) {
        return workflowService.close(id);
    }

}
