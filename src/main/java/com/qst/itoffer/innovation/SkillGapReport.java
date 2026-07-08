package com.qst.itoffer.innovation;

import java.util.ArrayList;
import java.util.List;

public class SkillGapReport {
    private int readinessScore;
    private String targetDirection;
    private List<String> ownedSkills = new ArrayList<String>();
    private List<String> missingSkills = new ArrayList<String>();
    private List<String> suggestions = new ArrayList<String>();

    public int getReadinessScore() {
        return readinessScore;
    }

    public void setReadinessScore(int readinessScore) {
        this.readinessScore = readinessScore;
    }

    public String getTargetDirection() {
        return targetDirection;
    }

    public void setTargetDirection(String targetDirection) {
        this.targetDirection = targetDirection;
    }

    public List<String> getOwnedSkills() {
        return ownedSkills;
    }

    public void setOwnedSkills(List<String> ownedSkills) {
        this.ownedSkills = ownedSkills;
    }

    public List<String> getMissingSkills() {
        return missingSkills;
    }

    public void setMissingSkills(List<String> missingSkills) {
        this.missingSkills = missingSkills;
    }

    public List<String> getSuggestions() {
        return suggestions;
    }

    public void setSuggestions(List<String> suggestions) {
        this.suggestions = suggestions;
    }
}
