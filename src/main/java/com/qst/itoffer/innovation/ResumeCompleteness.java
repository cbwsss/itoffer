package com.qst.itoffer.innovation;

import java.util.ArrayList;
import java.util.List;

public class ResumeCompleteness {
    private int score;
    private String level;
    private List<String> missingItems = new ArrayList<String>();
    private List<String> suggestions = new ArrayList<String>();

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public List<String> getMissingItems() {
        return missingItems;
    }

    public void setMissingItems(List<String> missingItems) {
        this.missingItems = missingItems;
    }

    public List<String> getSuggestions() {
        return suggestions;
    }

    public void setSuggestions(List<String> suggestions) {
        this.suggestions = suggestions;
    }
}
