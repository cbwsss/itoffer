package com.qst.itoffer.servlet;

import com.qst.itoffer.dao.ApplicantDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/ApplicantRegisterServlet")
public class ApplicantRegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public ApplicantRegisterServlet() {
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

        String type = request.getParameter("type");
        String email = request.getParameter("email");
        ApplicantDAO dao = new ApplicantDAO();

        if ("emailAjaxValidate".equals(type)) {
            boolean flag = dao.isExistEmail(email);
            if (flag) {
                out.print("邮箱已被注册！");
            } else {
                out.print("邮箱可以使用！");
            }
        } else {
            String password = request.getParameter("password");
            boolean flag = dao.isExistEmail(email);
            if (flag) {
                out.print("<script type='text/javascript'>");
                out.print("alert('邮箱已被注册，请重新输入！');");
                out.print("window.location='applicant_register.jsp';");
                out.print("</script>");
            } else {
                dao.save(email, password);
                response.sendRedirect("applicant_login.jsp");
            }
        }
    }
}
