package com.qst.itoffer.servlet;

import com.qst.itoffer.bean.Company;
import com.qst.itoffer.bean.Job;
import com.qst.itoffer.bean.User;
import com.qst.itoffer.dao.CompanyDAO;
import com.qst.itoffer.dao.JobDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

@WebServlet("/JobServlet")
public class JobServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        this.doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String type = request.getParameter("type");
        JobDAO jobdao = new JobDAO();
        CompanyDAO companydao = new CompanyDAO();

        if ("list".equals(type)) {
            int scopedCompanyId = scopedCompanyId(request);
            List<Job> joblist = jobdao.selectAll(scopedCompanyId);
            List<Company> companylist = companydao.selectAllCompanyName();
            request.setAttribute("joblist", joblist);
            request.setAttribute("companylist", companylist);
            request.getRequestDispatcher("manage/jobList.jsp").forward(request, response);
        } else if ("query".equals(type)) {
            int companyId = scopedCompanyId(request);
            if (companyId == 0) {
                companyId = Integer.parseInt(request.getParameter("companyId"));
            }
            String jobName = request.getParameter("jobName");
            List<Job> joblist = jobdao.query(companyId, jobName);
            List<Company> companylist = companydao.selectAllCompanyName();
            request.setAttribute("joblist", joblist);
            request.setAttribute("companylist", companylist);
            request.getRequestDispatcher("manage/jobList.jsp").forward(request, response);
        } else if ("select".equals(type)) {
            String jobid = request.getParameter("jobid");
            Optional<Job> selectedJob = jobdao.getJobByID(jobid);
            Job job = selectedJob.orElse(null);
            request.setAttribute("job", job);
            request.setAttribute("company", job == null ? null : job.getCompany());
            request.getRequestDispatcher("recruit/job.jsp").forward(request, response);
        }
    }

    private int scopedCompanyId(HttpServletRequest request) {
        Object value = request.getSession().getAttribute("SESSION_USER");
        if (value instanceof User) {
            User user = (User) value;
            if (user.getUserRole() == 2 && user.getUserCompanyId() > 0) {
                return user.getUserCompanyId();
            }
        }
        return 0;
    }
}
