package com.qst.itoffer.servlet;

import com.qst.itoffer.bean.Company;
import com.qst.itoffer.bean.Job;
import com.qst.itoffer.dao.CompanyDAO;
import com.qst.itoffer.dao.JobDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/CompanyViewServlet")
public class CompanyViewServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public CompanyViewServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String type = request.getParameter("type");
        if ("select".equals(type)) {
            response.setHeader("Cache-Control", "no-store, no-cache, must-revalidate, max-age=0");
            response.setHeader("Pragma", "no-cache");
            response.setDateHeader("Expires", 0);
            String companyID = request.getParameter("id");

            CompanyDAO dao = new CompanyDAO();
            Company company = dao.selectById(Integer.parseInt(companyID));
            request.setAttribute("company", company);

            JobDAO jobdao = new JobDAO();
            List<Job> jobList = jobdao.getJobListByCompanyID(companyID);
            request.setAttribute("joblist", jobList);

            request.getRequestDispatcher("recruit/company.jsp").forward(request, response);
        }
    }
}
