package com.gauri.fakejobdetector.model;

public class DashboardResponse {

    private long totalJobs;
    private long realJobs;
    private long fakeJobs;
    private long suspiciousJobs;
    private double averageRiskScore;

    public DashboardResponse() {
    }

    public long getTotalJobs() {
        return totalJobs;
    }

    public void setTotalJobs(long totalJobs) {
        this.totalJobs = totalJobs;
    }

    public long getRealJobs() {
        return realJobs;
    }

    public void setRealJobs(long realJobs) {
        this.realJobs = realJobs;
    }

    public long getFakeJobs() {
        return fakeJobs;
    }

    public void setFakeJobs(long fakeJobs) {
        this.fakeJobs = fakeJobs;
    }

    public long getSuspiciousJobs() {
        return suspiciousJobs;
    }

    public void setSuspiciousJobs(long suspiciousJobs) {
        this.suspiciousJobs = suspiciousJobs;
    }

    public double getAverageRiskScore() {
        return averageRiskScore;
    }

    public void setAverageRiskScore(double averageRiskScore) {
        this.averageRiskScore = averageRiskScore;
    }
}