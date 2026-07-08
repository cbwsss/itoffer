package com.qst.itoffer.innovation;

import com.qst.itoffer.bean.Job;
import com.qst.itoffer.bean.JobApply;
import com.qst.itoffer.bean.ResumeBasicinfo;

public class ApplicationRanking {
    private JobApply application;
    private Job job;
    private ResumeBasicinfo resume;
    private MatchResult match;

    public JobApply getApplication() {
        return application;
    }

    public void setApplication(JobApply application) {
        this.application = application;
    }

    public Job getJob() {
        return job;
    }

    public void setJob(Job job) {
        this.job = job;
    }

    public ResumeBasicinfo getResume() {
        return resume;
    }

    public void setResume(ResumeBasicinfo resume) {
        this.resume = resume;
    }

    public MatchResult getMatch() {
        return match;
    }

    public void setMatch(MatchResult match) {
        this.match = match;
    }
}
