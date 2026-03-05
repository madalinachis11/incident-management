package com.example.incident_management.service;

import com.example.incident_management.dto.DashboardOverviewDto;
import com.example.incident_management.enums.IncidentStatus;
import com.example.incident_management.enums.IssueStatus;
import com.example.incident_management.enums.ResourceAvailability;
import com.example.incident_management.repository.IncidentRepository;
import com.example.incident_management.repository.ResourceRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class DashboardService {

    private final IncidentRepository incidentRepository;
    private final ResourceRepository resourceRepository;

    public DashboardService(IncidentRepository incidentRepository,
                            ResourceRepository resourceRepository) {
        this.incidentRepository = incidentRepository;
        this.resourceRepository = resourceRepository;
    }

    public DashboardOverviewDto getOverview() {
        DashboardOverviewDto dto = new DashboardOverviewDto();

        DashboardOverviewDto.Kpis kpis = new DashboardOverviewDto.Kpis();

        kpis.setOpenIssues(
                incidentRepository.countByStatusNotIn(
                        List.of(IncidentStatus.CLOSED)
                )
        );

        kpis.setInProgress(
                incidentRepository.countByAssigneeIsNotNullAndStatusNot(
                        IncidentStatus.CLOSED
                )
        );

        kpis.setResourcesBusy(
                resourceRepository.countByAvailability(ResourceAvailability.BUSY)
        );

        kpis.setResolvedToday(
                incidentRepository.countByStatus(IncidentStatus.CLOSED)
        );

        dto.setKpis(kpis);

        dto.setIssuesByStatus(List.of(
                status("OPEN", IncidentStatus.OPEN),
                status("IN_PROGRESS", IncidentStatus.ACKNOWLEDGED),
                status("RESOLVED", IncidentStatus.CLOSED)
        ));

        DashboardOverviewDto.Resources r = new DashboardOverviewDto.Resources();
        r.setBusy(resourceRepository.countByAvailability(ResourceAvailability.BUSY));
        r.setTotal(resourceRepository.count());
        dto.setResources(r);

        return dto;
    }

    private DashboardOverviewDto.IssueStatusCount status(String name, IncidentStatus status) {
        DashboardOverviewDto.IssueStatusCount c = new DashboardOverviewDto.IssueStatusCount();
        c.setName(name);
        c.setValue(incidentRepository.countByStatus(status));
        return c;
    }
}
