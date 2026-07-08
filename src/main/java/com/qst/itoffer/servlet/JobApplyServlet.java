package com.qst.itoffer.servlet;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.qst.itoffer.bean.Applicant;
import com.qst.itoffer.bean.Company;
import com.qst.itoffer.bean.Job;
import com.qst.itoffer.bean.JobApply;
import com.qst.itoffer.bean.PageBean;
import com.qst.itoffer.dao.CompanyDAO;
import com.qst.itoffer.dao.JobApplyDAO;
import com.qst.itoffer.dao.JobDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/JobApplyServlet")
public class JobApplyServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final int PAGE_SIZE = 10;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        this.doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String type = request.getParameter("type");

        if ("apply".equals(type)) {
            String jobid = request.getParameter("jobid");
            Applicant applicant = getSessionApplicant(request);
            if (applicant == null) {
                response.sendRedirect("applicant_login.jsp");
                return;
            }
            JobApplyDAO dao = new JobApplyDAO();
            dao.save(jobid, applicant.getApplicantId());
            response.sendRedirect("JobApplyServlet?type=myapply");
        } else if ("myapply".equals(type)) {
            Applicant applicant = getSessionApplicant(request);
            if (applicant == null) {
                response.sendRedirect("applicant_login.jsp");
                return;
            }
            JobApplyDAO dao = new JobApplyDAO();
            List<JobApply> jobList = dao.getJobApplyList(applicant.getApplicantId());
            request.setAttribute("jobList", jobList);
            request.getRequestDispatcher("applicant/jobApply.jsp").forward(request, response);
        } else if ("companyNameList".equals(type)) {
            response.setContentType("application/json;charset=UTF-8");
            ObjectMapper mapper = new ObjectMapper();
            CompanyDAO dao = new CompanyDAO();
            List<Company> companylist = dao.selectAllCompanyName();
            mapper.writeValue(response.getWriter(), companylist);
        } else if ("jobNameList".equals(type)) {
            response.setContentType("application/json;charset=UTF-8");
            ObjectMapper mapper = new ObjectMapper();
            int companyId = parseInt(request.getParameter("companyId"), 0);
            JobDAO dao = new JobDAO();
            List<Job> joblist = dao.selectJobNameByCompany(companyId);
            mapper.writeValue(response.getWriter(), joblist);
        } else if ("query".equals(type)) {
            response.setContentType("application/json;charset=UTF-8");
            ObjectMapper mapper = new ObjectMapper();
            String companyId = request.getParameter("companyId");
            String jobId = request.getParameter("jobId");
            String startDate = request.getParameter("startDate");
            String endDate = request.getParameter("endDate");
            int pageNo = parseInt(request.getParameter("pageNo"), 1);

            JobApplyDAO dao = new JobApplyDAO();
            int recordCount = dao.getRecordCount(companyId, jobId, startDate, endDate);
            List<JobApply> applylist = dao.queryPage(companyId, jobId, startDate, endDate, pageNo, PAGE_SIZE);

            PageBean<JobApply> pageBean = new PageBean<JobApply>();
            pageBean.setPageNo(pageNo);
            pageBean.setPageSize(PAGE_SIZE);
            pageBean.setRecordCount(recordCount);
            pageBean.setPageData(applylist);
            mapper.writeValue(response.getWriter(), pageBean);
        } else if ("updateState".equals(type)) {
            response.setContentType("application/json;charset=UTF-8");
            int applyId = parseInt(request.getParameter("applyId"), 0);
            int applyState = parseInt(request.getParameter("applyState"), 0);

            Map<String, Object> result = new HashMap<String, Object>();
            if (applyId <= 0 || (applyState != 2 && applyState != 3)) {
                result.put("success", false);
                result.put("message", "参数错误");
            } else {
                JobApplyDAO dao = new JobApplyDAO();
                boolean updated = dao.updateApplyState(applyId, applyState);
                result.put("success", updated);
                result.put("message", updated ? "操作成功" : "操作失败");
            }

            ObjectMapper mapper = new ObjectMapper();
            mapper.writeValue(response.getWriter(), result);
        }
    }

    private int parseInt(String value, int defaultValue) {
        if (value == null || "".equals(value)) {
            return defaultValue;
        }
        return Integer.parseInt(value);
    }

    private Applicant getSessionApplicant(HttpServletRequest request) {
        Object value = request.getSession().getAttribute("SESSION_APPLICANT");
        return value instanceof Applicant ? (Applicant) value : null;
    }
}
