package com.example.incident_management.service;

import com.example.incident_management.model.Resource;
import com.example.incident_management.repository.ResourceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResourceService {

    private final ResourceRepository resourceRepository;

    public ResourceService(ResourceRepository resourceRepository) {
        this.resourceRepository = resourceRepository;
    }

    public Resource create(Resource resource) {
        return resourceRepository.save(resource);
    }

    public List<Resource> findAll() {
        return resourceRepository.findAll();
    }

    public Resource findById(Long id) {
        return resourceRepository.findById(id).orElseThrow();
    }

    public Resource update(Long id, Resource updated) {
        Resource existing = findById(id);
        existing.setName(updated.getName());
        existing.setAvailability(updated.getAvailability());
        return resourceRepository.save(existing);
    }

    public void delete(Long id) {
        resourceRepository.deleteById(id);
    }
}
