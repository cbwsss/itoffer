package com.qst.itoffer.filter;

import java.io.IOException;

import javax.servlet.DispatcherType;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.annotation.WebInitParam;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebFilter(
        urlPatterns = {
                "/applicant/*",
                "/JobApplyServlet",
                "/ResumeBasicinfoServlet",
                "/ResumeExtraServlet",
                "/ResumePicUploadServlet"
        },
        initParams = {
                @WebInitParam(name = "loginPage", value = "applicant_login.jsp")
        },
        dispatcherTypes = {
                DispatcherType.REQUEST,
                DispatcherType.FORWARD
        })
public class ApplicantAuthorityFilter implements Filter {
    private String loginPage = "applicant_login.jsp";

    public ApplicantAuthorityFilter() {
    }

    public void init(FilterConfig fConfig) throws ServletException {
        loginPage = fConfig.getInitParameter("loginPage");
        if (loginPage == null) {
            loginPage = "applicant_login.jsp";
        }
    }

    public void destroy() {
        this.loginPage = null;
    }

    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        if (!(request instanceof HttpServletRequest) || !(response instanceof HttpServletResponse)) {
            chain.doFilter(request, response);
            return;
        }
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        HttpSession session = req.getSession();

        if (isAllowedJobApplyRequest(req)) {
            chain.doFilter(request, response);
            return;
        }

        if (session.getAttribute("SESSION_APPLICANT") == null) {
            String requestPath = req.getRequestURI();
            if (req.getQueryString() != null) {
                requestPath += "?" + req.getQueryString();
            }
            req.setAttribute("requestPath", requestPath);
            req.getRequestDispatcher("/" + loginPage).forward(request, response);
            return;
        }

        chain.doFilter(request, response);
    }

    private boolean isAllowedJobApplyRequest(HttpServletRequest req) {
        if (!"/JobApplyServlet".equals(req.getServletPath())) {
            return false;
        }
        String type = req.getParameter("type");
        return !"apply".equals(type) && !"myapply".equals(type);
    }
}
