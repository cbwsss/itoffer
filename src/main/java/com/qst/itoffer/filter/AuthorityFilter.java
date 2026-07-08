package com.qst.itoffer.filter;

import java.io.IOException;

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
                "/manage/*",
                "/CompanyAddServlet",
                "/CompanyServlet",
                "/JobApplyServlet",
                "/JobServlet",
                "/ResumeServlet",
                "/UserAddServlet",
                "/UserServlet"
        },
        initParams = {
                @WebInitParam(name = "loginPage", value = "login.jsp")
        })
public class AuthorityFilter implements Filter {
    private String loginPage;

    public AuthorityFilter() {
    }

    public void init(FilterConfig fConfig) throws ServletException {
        loginPage = fConfig.getInitParameter("loginPage");
        if (loginPage == null) {
            loginPage = "login.jsp";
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

        if (isAllowedUserServletRequest(req) || isAllowedCompanyServletRequest(req)
                || isAllowedJobServletRequest(req) || isAllowedJobApplyServletRequest(req)) {
            chain.doFilter(request, response);
            return;
        }

        if (session.getAttribute("SESSION_USER") == null) {
            resp.sendRedirect(req.getContextPath() + "/" + loginPage);
        } else {
            chain.doFilter(request, response);
        }
    }

    private boolean isAllowedUserServletRequest(HttpServletRequest req) {
        if (!"/UserServlet".equals(req.getServletPath())) {
            return false;
        }
        String type = req.getParameter("type");
        return "login".equals(type) || "Code".equals(type);
    }

    private boolean isAllowedCompanyServletRequest(HttpServletRequest req) {
        if (!"/CompanyServlet".equals(req.getServletPath())) {
            return false;
        }
        return "pageList".equals(req.getParameter("type"));
    }

    private boolean isAllowedJobServletRequest(HttpServletRequest req) {
        if (!"/JobServlet".equals(req.getServletPath())) {
            return false;
        }
        return "select".equals(req.getParameter("type"));
    }

    private boolean isAllowedJobApplyServletRequest(HttpServletRequest req) {
        if (!"/JobApplyServlet".equals(req.getServletPath())) {
            return false;
        }
        String type = req.getParameter("type");
        return "apply".equals(type) || "myapply".equals(type);
    }
}
