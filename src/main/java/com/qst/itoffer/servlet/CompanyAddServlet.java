package com.qst.itoffer.servlet;

import com.qst.itoffer.bean.Company;
import com.qst.itoffer.dao.CompanyDAO;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

@WebServlet("/CompanyAddServlet")
@MultipartConfig
public class CompanyAddServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public CompanyAddServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String companyName = request.getParameter("companyName");
        String companyArea = request.getParameter("companyArea");
        String companySize = request.getParameter("companySize");
        String companyType = request.getParameter("companyType");
        String companyBrief = request.getParameter("companyBrief");
        int companyState = (request.getParameter("companyState") == null)
                ? 1 : Integer.parseInt(request.getParameter("companyState"));
        int companySort = (request.getParameter("companySort") == null || request.getParameter("companySort").isEmpty())
                ? 0 : Integer.parseInt(request.getParameter("companySort"));

        Part part = request.getPart("companyPic");
        String fileName = part.getSubmittedFileName();
        String newFileName = System.currentTimeMillis() + fileName.substring(fileName.lastIndexOf("."));

        String filePath = getServletContext().getRealPath("/") + "upload/companyPic";
        getServletContext().log("upload path: " + filePath);
        File dir = new File(filePath);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        part.write(filePath + "/" + newFileName);

        Company company = new Company(companyName, companyArea, companySize, companyType,
                companyBrief, companyState, companySort, 0, newFileName);
        CompanyDAO dao = new CompanyDAO();
        dao.save(company);

        out.print("<script type='text/javascript'>");
        out.print("alert('企业信息添加成功！');");
        out.print("window.location='CompanyServlet?type=list';");
        out.print("</script>");
    }
}
