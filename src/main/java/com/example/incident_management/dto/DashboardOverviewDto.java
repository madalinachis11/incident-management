package com.example.incident_management.dto;

import java.util.List;

public class DashboardOverviewDto {

    private Kpis kpis;
    private List<IssueStatusCount> issuesByStatus;
    private Resources resources;

    public Kpis getKpis() {
        return kpis;
    }

    public void setKpis(Kpis kpis) {
        this.kpis = kpis;
    }

    public List<IssueStatusCount> getIssuesByStatus() {
        return issuesByStatus;
    }

    public void setIssuesByStatus(List<IssueStatusCount> issuesByStatus) {
        this.issuesByStatus = issuesByStatus;
    }

    public Resources getResources() {
        return resources;
    }

    public void setResources(Resources resources) {
        this.resources = resources;
    }

    public static class Kpis {
        private long openIssues;
        private long inProgress;
        private long resolvedToday;
        private long resourcesBusy;

        public long getOpenIssues() {
            return openIssues;
        }

        public void setOpenIssues(long openIssues) {
            this.openIssues = openIssues;
        }

        public long getInProgress() {
            return inProgress;
        }

        public void setInProgress(long inProgress) {
            this.inProgress = inProgress;
        }

        public long getResolvedToday() {
            return resolvedToday;
        }

        public void setResolvedToday(long resolvedToday) {
            this.resolvedToday = resolvedToday;
        }

        public long getResourcesBusy() {
            return resourcesBusy;
        }

        public void setResourcesBusy(long resourcesBusy) {
            this.resourcesBusy = resourcesBusy;
        }
    }

    public static class IssueStatusCount {
        private String name;
        private long value;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public long getValue() {
            return value;
        }

        public void setValue(long value) {
            this.value = value;
        }
    }

    public static class Resources {
        private long busy;
        private long total;

        public long getBusy() {
            return busy;
        }

        public void setBusy(long busy) {
            this.busy = busy;
        }

        public long getTotal() {
            return total;
        }

        public void setTotal(long total) {
            this.total = total;
        }
    }
}
