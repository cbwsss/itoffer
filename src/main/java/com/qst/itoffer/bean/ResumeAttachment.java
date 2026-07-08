package com.qst.itoffer.bean;

public class ResumeAttachment {
    private int id;
    private int basicinfoId;
    private String fileName;
    private String filePath;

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

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }
}
