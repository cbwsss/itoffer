package com.qst.itoffer.bean;

import com.qst.itoffer.dao.UserDAO;

import java.util.ArrayList;
import java.util.List;

public class UserPageBean {
    private int pageSize = 10;
    private int pageNo = 1;
    private int totalPages;
    private List<User> pageData = new ArrayList<User>();
    private boolean hasNextPage;
    private boolean hasPreviousPage;

    public UserPageBean() {
    }

    public UserPageBean(int pageSize, int pageNo) {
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
        if (pageNo > 0) {
            this.pageNo = pageNo;
        }
    }

    public int getTotalPages() {
        UserDAO dao = new UserDAO();
        int recordCount = dao.getRecordCount();
        totalPages = (recordCount + pageSize - 1) / pageSize;
        return totalPages;
    }

    public void setTotalPages(int totalPages) {
        this.totalPages = totalPages;
    }

    public List<User> getPageData() {
        UserDAO dao = new UserDAO();
        pageData = dao.getUserPageList(pageNo, pageSize);
        return pageData;
    }

    public void setPageData(List<User> pageData) {
        this.pageData = pageData;
    }

    public boolean isHasNextPage() {
        hasNextPage = this.getPageNo() < this.getTotalPages();
        return hasNextPage;
    }

    public void setHasNextPage(boolean hasNextPage) {
        this.hasNextPage = hasNextPage;
    }

    public boolean isHasPreviousPage() {
        hasPreviousPage = this.getPageNo() > 1;
        return hasPreviousPage;
    }

    public void setHasPreviousPage(boolean hasPreviousPage) {
        this.hasPreviousPage = hasPreviousPage;
    }
}
