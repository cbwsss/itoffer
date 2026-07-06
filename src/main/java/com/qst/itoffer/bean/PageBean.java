package com.qst.itoffer.bean;

import java.util.ArrayList;
import java.util.List;

public class PageBean<T> {
    private int pageSize = 10;
    private int pageNo = 1;
    private int totalPages;
    private int recordCount;
    private List<T> pageData = new ArrayList<T>();
    private boolean hasNextPage;
    private boolean hasPreviousPage;

    public PageBean() {
    }

    public PageBean(int pageSize, int pageNo) {
        this.pageSize = pageSize;
        this.pageNo = pageNo;
    }

    public int getPageSize() {
        return pageSize;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public int getPageNo() {
        return pageNo;
    }

    public void setPageNo(int pageNo) {
        this.pageNo = pageNo;
    }

    public int getTotalPages() {
        return (recordCount + pageSize - 1) / pageSize;
    }

    public void setTotalPages(int totalPages) {
        this.totalPages = totalPages;
    }

    public int getRecordCount() {
        return recordCount;
    }

    public void setRecordCount(int recordCount) {
        this.recordCount = recordCount;
    }

    public List<T> getPageData() {
        return pageData;
    }

    public void setPageData(List<T> pageData) {
        this.pageData = pageData;
    }

    public boolean isHasNextPage() {
        return (this.getPageNo() < this.getTotalPages());
    }

    public void setHasNextPage(boolean hasNextPage) {
        this.hasNextPage = hasNextPage;
    }

    public boolean isHasPreviousPage() {
        return (this.getPageNo() > 1);
    }

    public void setHasPreviousPage(boolean hasPreviousPage) {
        this.hasPreviousPage = hasPreviousPage;
    }
}
