package com.qst.itoffer.bean;

public class ResumeProject {
    private int id;
    private int basicinfoId;
    private String projectName;
    private String projectTime;
    private String position;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getBasicinfoId() {
        return basicinfoId;
    }

    public void setBasicinfoId(int basicinfoId) {
        this.basicinfoId = basicinfoId;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getProjectTime() {
        return projectTime;
    }

    public void setProjectTime(String projectTime) {
        this.projectTime = projectTime;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }
}
