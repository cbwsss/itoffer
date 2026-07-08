package com.qst.itoffer.innovation;

import com.qst.itoffer.bean.Job;

import java.util.ArrayList;
import java.util.List;

public class MatchResult {
    private Job job;
    private int score;
    private List<String> reasons = new ArrayList<String>();
    private List<String> suggestions = new ArrayList<String>();

    public Job getJob() {
        return job;
    }

    public void setJob(Job job) {
        this.job = job;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public List<String> getReasons() {
        return reasons;
    }

    public void setReasons(List<String> reasons) {
        this.reasons = reasons;
    }

    public List<String> getSuggestions() {
        return suggestions;
    }

    public void setSuggestions(List<String> suggestions) {
        this.suggestions = suggestions;
    }
}
