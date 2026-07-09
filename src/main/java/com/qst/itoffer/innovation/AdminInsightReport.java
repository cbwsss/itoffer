package com.qst.itoffer.innovation;

import java.util.ArrayList;
import java.util.List;

public class AdminInsightReport {
    private DashboardStats stats;
    private List<TopItem> alerts = new ArrayList<TopItem>();
    private List<TopItem> focusItems = new ArrayList<TopItem>();
    private List<ActionItem> quickActions = new ArrayList<ActionItem>();
    private List<JobInsight> hotJobs = new ArrayList<JobInsight>();
    private List<SalaryInsight> highSalaryJobs = new ArrayList<SalaryInsight>();
    private List<ApplicationRanking> topCandidates = new ArrayList<ApplicationRanking>();
    private long generatedAt;
    private int cacheSeconds;
    private int roleCode;
    private String roleName;
    private String scopeName;

    public DashboardStats getStats() {
        return stats;
    }

    public void setStats(DashboardStats stats) {
        this.stats = stats;
    }

    public List<TopItem> getAlerts() {
        return alerts;
    }

    public void setAlerts(List<TopItem> alerts) {
        this.alerts = alerts;
    }

    public List<TopItem> getFocusItems() {
        return focusItems;
    }

    public void setFocusItems(List<TopItem> focusItems) {
        this.focusItems = focusItems;
    }

    public List<ActionItem> getQuickActions() {
        return quickActions;
    }

    public void setQuickActions(List<ActionItem> quickActions) {
        this.quickActions = quickActions;
    }

    public List<JobInsight> getHotJobs() {
        return hotJobs;
    }

    public void setHotJobs(List<JobInsight> hotJobs) {
        this.hotJobs = hotJobs;
    }

    public List<SalaryInsight> getHighSalaryJobs() {
        return highSalaryJobs;
    }

    public void setHighSalaryJobs(List<SalaryInsight> highSalaryJobs) {
        this.highSalaryJobs = highSalaryJobs;
    }

    public List<ApplicationRanking> getTopCandidates() {
        return topCandidates;
    }

    public void setTopCandidates(List<ApplicationRanking> topCandidates) {
        this.topCandidates = topCandidates;
    }

    public long getGeneratedAt() {
        return generatedAt;
    }

    public void setGeneratedAt(long generatedAt) {
        this.generatedAt = generatedAt;
    }

    public int getCacheSeconds() {
        return cacheSeconds;
    }

    public void setCacheSeconds(int cacheSeconds) {
        this.cacheSeconds = cacheSeconds;
    }

    public int getRoleCode() {
        return roleCode;
    }

    public void setRoleCode(int roleCode) {
        this.roleCode = roleCode;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    public String getScopeName() {
        return scopeName;
    }

    public void setScopeName(String scopeName) {
        this.scopeName = scopeName;
    }
}
