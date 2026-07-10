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
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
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
            List<Company> companylist = visibleCompanies(companydao, scopedCompanyId);
            request.setAttribute("joblist", joblist);
            request.setAttribute("companylist", companylist);
            request.setAttribute("scopedCompanyId", scopedCompanyId);
            request.setAttribute("message", request.getParameter("message"));
            request.getRequestDispatcher("manage/jobList.jsp").forward(request, response);
        } else if ("query".equals(type)) {
            int companyId = scopedCompanyId(request);
            if (companyId == 0) {
                companyId = parseInt(request.getParameter("companyId"), 0);
            }
            String jobName = request.getParameter("jobName");
            List<Job> joblist = jobdao.query(companyId, jobName);
            List<Company> companylist = visibleCompanies(companydao, scopedCompanyId(request));
            request.setAttribute("joblist", joblist);
            request.setAttribute("companylist", companylist);
            request.setAttribute("scopedCompanyId", scopedCompanyId(request));
            request.getRequestDispatcher("manage/jobList.jsp").forward(request, response);
        } else if ("addPage".equals(type)) {
            if (!canManageJobs(request)) {
                redirectWithMessage(response, "只有系统管理员或已绑定企业的企业管理员才能添加职位");
                return;
            }
            int scopedCompanyId = scopedCompanyId(request);
            request.setAttribute("companylist", visibleCompanies(companydao, scopedCompanyId));
            request.setAttribute("scopedCompanyId", scopedCompanyId);
            request.getRequestDispatcher("manage/jobAdd.jsp").forward(request, response);
        } else if ("add".equals(type)) {
            if (!canManageJobs(request)) {
                redirectWithMessage(response, "当前账号没有职位维护权限");
                return;
            }
            int companyId = effectiveCompanyId(request, parseInt(request.getParameter("companyId"), 0));
            Job job = readJob(request, 0, companyId);
            if (companyId <= 0 || job == null) {
                redirectWithMessage(response, "职位信息不完整或当前账号没有绑定企业");
                return;
            }
            redirectWithMessage(response, jobdao.save(job, companyId) ? "职位添加成功，前台刷新后即可看到" : "职位添加失败，请检查数据库连接");
        } else if ("updateSelect".equals(type)) {
            if (!canManageJobs(request)) {
                redirectWithMessage(response, "当前账号没有职位维护权限");
                return;
            }
            int jobId = parseInt(request.getParameter("jobId"), 0);
            int scopedCompanyId = scopedCompanyId(request);
            Optional<Job> selectedJob = jobdao.getManageJobById(jobId, scopedCompanyId);
            if (!selectedJob.isPresent()) {
                redirectWithMessage(response, "未找到可修改的职位，或该职位不属于当前企业");
                return;
            }
            request.setAttribute("job", selectedJob.get());
            request.setAttribute("companylist", visibleCompanies(companydao, scopedCompanyId));
            request.setAttribute("scopedCompanyId", scopedCompanyId);
            request.getRequestDispatcher("manage/jobUpdate.jsp").forward(request, response);
        } else if ("update".equals(type)) {
            if (!canManageJobs(request)) {
                redirectWithMessage(response, "当前账号没有职位维护权限");
                return;
            }
            int requestedCompanyId = parseInt(request.getParameter("companyId"), 0);
            int companyId = effectiveCompanyId(request, requestedCompanyId);
            Job job = readJob(request, parseInt(request.getParameter("jobId"), 0), companyId);
            if (companyId <= 0 || job == null) {
                redirectWithMessage(response, "职位信息不完整或当前账号没有绑定企业");
                return;
            }
            redirectWithMessage(response, jobdao.update(job, companyId) ? "职位修改成功" : "职位修改失败，不能修改其他企业的职位");
        } else if ("delete".equals(type)) {
            if (!canManageJobs(request)) {
                redirectWithMessage(response, "当前账号没有职位维护权限");
                return;
            }
            int jobId = parseInt(request.getParameter("jobId"), 0);
            int scopedCompanyId = scopedCompanyId(request);
            if (jobId <= 0) {
                redirectWithMessage(response, "职位编号无效");
                return;
            }
            redirectWithMessage(response, jobdao.delete(jobId, scopedCompanyId)
                    ? "职位删除成功，关联投递记录已清理"
                    : "职位删除失败，不能删除其他企业的职位");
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

    private int effectiveCompanyId(HttpServletRequest request, int requestedCompanyId) {
        Object value = request.getSession().getAttribute("SESSION_USER");
        if (value instanceof User && ((User) value).getUserRole() == 2) {
            return ((User) value).getUserCompanyId();
        }
        return requestedCompanyId;
    }

    private boolean canManageJobs(HttpServletRequest request) {
        Object value = request.getSession().getAttribute("SESSION_USER");
        if (!(value instanceof User)) {
            return false;
        }
        User user = (User) value;
        return user.getUserRole() == 1 || (user.getUserRole() == 2 && user.getUserCompanyId() > 0);
    }

    private List<Company> visibleCompanies(CompanyDAO companydao, int scopedCompanyId) {
        if (scopedCompanyId > 0) {
            List<Company> list = new ArrayList<Company>();
            Company company = companydao.selectById(scopedCompanyId);
            if (company != null && company.getCompanyId() > 0) {
                list.add(company);
            }
            return list;
        }
        return companydao.selectAllCompanyName();
    }

    private Job readJob(HttpServletRequest request, int jobId, int companyId) {
        String jobName = request.getParameter("jobName");
        String jobSalary = request.getParameter("jobSalary");
        String jobArea = request.getParameter("jobArea");
        String jobDesc = request.getParameter("jobDesc");
        int hiringNum = parseInt(request.getParameter("jobHiringnum"), -1);
        int jobState = parseInt(request.getParameter("jobState"), 1);
        Timestamp endDate = parseEndDate(request.getParameter("jobEnddate"));
        if (jobId < 0 || companyId <= 0 || isBlank(jobName) || isBlank(jobSalary)
                || isBlank(jobArea) || hiringNum < 0 || endDate == null
                || (jobState != 1 && jobState != 2 && jobState != 3)) {
            return null;
        }
        Company company = new Company();
        company.setCompanyId(companyId);
        Job job = new Job();
        job.setJobId(jobId);
        job.setCompany(company);
        job.setJobName(jobName.trim());
        job.setJobHiringnum(hiringNum);
        job.setJobSalary(jobSalary.trim());
        job.setJobArea(jobArea.trim());
        job.setJobDesc(jobDesc == null ? "" : jobDesc.trim());
        job.setJobEnddate(endDate);
        job.setJobState(jobState);
        return job;
    }

    private Timestamp parseEndDate(String value) {
        if (isBlank(value)) {
            return null;
        }
        String normalized = value.trim();
        DateTimeFormatter[] formats = new DateTimeFormatter[] {
                DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm"),
                DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"),
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"),
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
        };
        for (DateTimeFormatter format : formats) {
            try {
                return Timestamp.valueOf(LocalDateTime.parse(normalized, format));
            } catch (DateTimeParseException ignored) {
                // Try the next supported browser/form format.
            }
        }
        return null;
    }

    private int parseInt(String value, int defaultValue) {
        if (value == null || value.trim().isEmpty()) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    private void redirectWithMessage(HttpServletResponse response, String message) throws IOException {
        String encodedMessage = URLEncoder.encode(message, StandardCharsets.UTF_8);
        response.sendRedirect("JobServlet?type=list&message=" + encodedMessage);
    }
}
