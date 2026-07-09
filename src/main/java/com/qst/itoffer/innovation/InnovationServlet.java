package com.qst.itoffer.innovation;

import com.qst.itoffer.bean.User;
import com.fasterxml.jackson.databind.ObjectMapper;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Optional;
import java.util.OptionalInt;

@WebServlet("/innovation")
public class InnovationServlet extends HttpServlet {
    private final InnovationService innovationService = new InnovationService();
    private final ObjectMapper objectMapper = new ObjectMapper();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");

        String action = request.getParameter("action");
        Object data;
        if ("dashboard".equals(action)) {
            data = innovationService.dashboardStats();
        } else if ("adminInsights".equals(action)) {
            Optional<User> user = currentUser(request);
            if (!user.isPresent()) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                data = new TopItem("unauthorized", 401);
            } else {
                data = innovationService.adminInsightReport(
                        user.get(),
                        intParam(request, "limit", 8),
                        intParam(request, "cacheSeconds", 60));
            }
        } else if ("completeness".equals(action)) {
            data = completeness(request);
        } else if ("match".equals(action)) {
            data = innovationService.matchByApplicantAndJob(
                    intParam(request, "applicantId", 0),
                    intParam(request, "jobId", 0));
        } else if ("recommendations".equals(action)) {
            data = innovationService.recommendJobs(
                    intParam(request, "applicantId", 0),
                    intParam(request, "limit", 10));
        } else if ("jobInsights".equals(action)) {
            data = innovationService.analyzeJobInsights(intParam(request, "limit", 10));
        } else if ("skillGap".equals(action)) {
            data = innovationService.analyzeSkillGap(intParam(request, "applicantId", 0));
        } else if ("salaryInsights".equals(action)) {
            data = innovationService.analyzeSalaryInsights(intParam(request, "limit", 10));
        } else if ("rankApplications".equals(action)) {
            OptionalInt companyId = nullableIntParam(request, "companyId");
            OptionalInt jobId = nullableIntParam(request, "jobId");
            data = innovationService.rankApplications(
                    companyId.isPresent() ? Integer.valueOf(companyId.getAsInt()) : null,
                    jobId.isPresent() ? Integer.valueOf(jobId.getAsInt()) : null,
                    intParam(request, "limit", 20));
        } else {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            data = new TopItem("error", 400);
        }

        objectMapper.writeValue(response.getWriter(), data);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

    private Object completeness(HttpServletRequest request) {
        int applicantId = intParam(request, "applicantId", 0);
        if (applicantId > 0) {
            return innovationService.resumeCompletenessByApplicantId(applicantId);
        }
        return innovationService.resumeCompletenessByResumeId(intParam(request, "resumeId", 0));
    }

    private Optional<User> currentUser(HttpServletRequest request) {
        Object value = request.getSession().getAttribute("SESSION_USER");
        return value instanceof User ? Optional.of((User) value) : Optional.<User>empty();
    }

    private OptionalInt nullableIntParam(HttpServletRequest request, String name) {
        String value = request.getParameter(name);
        if (value == null || value.trim().isEmpty()) {
            return OptionalInt.empty();
        }
        return OptionalInt.of(intParam(request, name, 0));
    }

    private int intParam(HttpServletRequest request, String name, int defaultValue) {
        String value = request.getParameter(name);
        if (value == null || value.trim().isEmpty()) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
}
