package com.example.incident_management.controller;

import com.example.incident_management.model.Resource;
import com.example.incident_management.service.ResourceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resources")
@CrossOrigin
public class ResourceController {

    private final ResourceService resourceService;

    public ResourceController(ResourceService resourceService) {
        this.resourceService = resourceService;
    }

    @GetMapping
    public List<Resource> getAll() {
        return resourceService.findAll();
    }

    @PostMapping
    public Resource create(@RequestBody Resource resource) {
        return resourceService.create(resource);
    }

    @PutMapping("/{id}")
    public Resource update(
            @PathVariable Long id,
            @RequestBody Resource resource
    ) {
        return resourceService.update(id, resource);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        resourceService.delete(id);
    }
}
