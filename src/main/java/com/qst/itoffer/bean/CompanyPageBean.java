package com.qst.itoffer.bean;

import com.qst.itoffer.dao.CompanyDAO;

import java.util.ArrayList;
import java.util.List;

public class CompanyPageBean {
    private int pageSize = 10;
    private int pageNo = 1;
    private int totalPages;
    private List<Company> pageData = new ArrayList<Company>();
    private boolean hasNextPage;
    private boolean hasPreviousPage;
    private boolean homePage;
    private String keyword;

    public CompanyPageBean() {
    }

    public CompanyPageBean(int pageSize, int pageNo) {
        this.pageSize = pageSize;
        this.pageNo = pageNo;
        this.homePage = true;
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
        if (pageNo > 0) {
            this.pageNo = pageNo;
        }
    }

    public int getTotalPages() {
        CompanyDAO dao = new CompanyDAO();
        int recordCount = homePage ? dao.getHomeRecordCount(keyword) : dao.getRecordCount();
        totalPages = (recordCount + pageSize - 1) / pageSize;
        return totalPages;
    }

    public List<Company> getPageData() {
        CompanyDAO dao = new CompanyDAO();
        if (homePage) {
            pageData = dao.getHomeCompanyPageList(pageNo, pageSize, keyword);
        } else {
            pageData = dao.getCompanyPageList(pageNo, pageSize);
        }
        return pageData;
    }

    public boolean isHomePage() {
        return homePage;
    }

    public void setHomePage(boolean homePage) {
        this.homePage = homePage;
    }

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword == null ? null : keyword.trim();
    }

    public boolean isHasNextPage() {
        hasNextPage = this.getPageNo() < this.getTotalPages();
        return hasNextPage;
    }

    public boolean isHasPreviousPage() {
        hasPreviousPage = this.getPageNo() > 1;
        return hasPreviousPage;
    }
}
