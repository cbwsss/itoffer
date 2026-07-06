package com.qst.itoffer.servlet;

import com.qst.itoffer.bean.Applicant;
import com.qst.itoffer.dao.ApplicantDAO;
import com.qst.itoffer.util.CookieEncryptTool;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/ApplicantLoginServlet")
public class ApplicantLoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public ApplicantLoginServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        this.doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String rememberMe = request.getParameter("rememberMe");
        String requestPath = request.getParameter("requestPath");

        ApplicantDAO dao = new ApplicantDAO();
        int applicantID = dao.login(email, password);
        if (applicantID != 0) {
            Applicant applicant = new Applicant(applicantID, email, password);
            request.getSession().setAttribute("SESSION_APPLICANT", applicant);
            rememberMe(rememberMe, email, password, request, response);

            if (requestPath != null && !"".equals(requestPath)) {
                response.sendRedirect(requestPath);
                return;
            }

            int resumeID = dao.isExistResume(applicantID);
            if (resumeID != 0) {
                request.getSession().setAttribute("SESSION_RESUMEID", resumeID);
                response.sendRedirect("index.jsp");
            } else {
                response.sendRedirect("applicant/resumeGuide.jsp");
            }
        } else {
            out.print("<script type='text/javascript'>");
            out.print("alert('用户名或密码错误，请重新输入！');");
            out.print("window.location='applicant_login.jsp';");
            out.print("</script>");
        }
    }

    private void rememberMe(String rememberMe, String email, String password,
                            HttpServletRequest request, HttpServletResponse response) {
        if ("true".equals(rememberMe)) {
            Cookie cookie = new Cookie("COOKIE_APPLICANTEMAIL", CookieEncryptTool.encodeBase64(email));
            cookie.setPath("/");
            cookie.setMaxAge(365 * 24 * 3600);
            response.addCookie(cookie);

            cookie = new Cookie("COOKIE_APPLICANTPWD", CookieEncryptTool.encodeBase64(password));
            cookie.setPath("/");
            cookie.setMaxAge(365 * 24 * 3600);
            response.addCookie(cookie);
        } else {
            Cookie[] cookies = request.getCookies();
            if (cookies != null) {
                for (Cookie cookie : cookies) {
                    if ("COOKIE_APPLICANTEMAIL".equals(cookie.getName())
                            || "COOKIE_APPLICANTPWD".equals(cookie.getName())) {
                        cookie.setMaxAge(0);
                        cookie.setPath("/");
                        response.addCookie(cookie);
                    }
                }
            }
        }
    }
}
