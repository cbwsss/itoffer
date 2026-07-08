package com.qst.itoffer.innovation;

import java.util.ArrayList;
import java.util.List;

public class DashboardStats {
    private int jobCount;
    private int resumeCount;
    private int applicationCount;
    private int companyCount;
    private List<TopItem> topJobs = new ArrayList<TopItem>();
    private List<TopItem> topAreas = new ArrayList<TopItem>();
    private List<TopItem> resumeCompletenessDistribution = new ArrayList<TopItem>();

    public int getJobCount() {
        return jobCount;
    }

    public void setJobCount(int jobCount) {
        this.jobCount = jobCount;
    }

    public int getResumeCount() {
        return resumeCount;
    }

    public void setResumeCount(int resumeCount) {
        this.resumeCount = resumeCount;
    }

    public int getApplicationCount() {
        return applicationCount;
    }

    public void setApplicationCount(int applicationCount) {
        this.applicationCount = applicationCount;
    }

    public int getCompanyCount() {
        return companyCount;
    }

    public void setCompanyCount(int companyCount) {
        this.companyCount = companyCount;
    }

    public List<TopItem> getTopJobs() {
        return topJobs;
    }

    public void setTopJobs(List<TopItem> topJobs) {
        this.topJobs = topJobs;
    }

    public List<TopItem> getTopAreas() {
        return topAreas;
    }

    public void setTopAreas(List<TopItem> topAreas) {
        this.topAreas = topAreas;
    }

    public List<TopItem> getResumeCompletenessDistribution() {
        return resumeCompletenessDistribution;
    }

    public void setResumeCompletenessDistribution(List<TopItem> resumeCompletenessDistribution) {
        this.resumeCompletenessDistribution = resumeCompletenessDistribution;
    }
}
