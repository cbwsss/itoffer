package com.qst.itoffer.innovation;

import com.qst.itoffer.bean.Job;

import java.util.ArrayList;
import java.util.List;

public class JobInsight {
    private Job job;
    private int heatScore;
    private String competitionLevel;
    private List<String> tags = new ArrayList<String>();

    public Job getJob() {
        return job;
    }

    public void setJob(Job job) {
        this.job = job;
    }

    public int getHeatScore() {
        return heatScore;
    }

    public void setHeatScore(int heatScore) {
        this.heatScore = heatScore;
    }

    public String getCompetitionLevel() {
        return competitionLevel;
    }

    public void setCompetitionLevel(String competitionLevel) {
        this.competitionLevel = competitionLevel;
    }

    public List<String> getTags() {
        return tags;
    }

    public void setTags(List<String> tags) {
        this.tags = tags;
    }
}
