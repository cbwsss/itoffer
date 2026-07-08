package com.qst.itoffer.bean;

public class ResumeEducation {
    private int id;
    private int basicinfoId;
    private String school;
    private String studyTime;
    private String degree;
    private String major;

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

    public String getSchool() {
        return school;
    }

    public void setSchool(String school) {
        this.school = school;
    }

    public String getStudyTime() {
        return studyTime;
    }

    public void setStudyTime(String studyTime) {
        this.studyTime = studyTime;
    }

    public String getDegree() {
        return degree;
    }

    public void setDegree(String degree) {
        this.degree = degree;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }
}
