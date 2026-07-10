package com.qst.itoffer.servlet;

import com.qst.itoffer.bean.Company;
import com.qst.itoffer.dao.CompanyDAO;

import java.io.File;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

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
        String newFileName = null;
        if (part != null && part.getSubmittedFileName() != null
                && !part.getSubmittedFileName().trim().isEmpty()) {
            String fileName = part.getSubmittedFileName();
            int extensionIndex = fileName.lastIndexOf('.');
            String extension = extensionIndex >= 0 ? fileName.substring(extensionIndex) : "";
            newFileName = System.currentTimeMillis() + extension;

            String filePath = getServletContext().getRealPath("/") + "upload/companyPic";
            File dir = new File(filePath);
            if (!dir.exists() && !dir.mkdirs()) {
                redirectWithMessage(response, "企业图片目录创建失败");
                return;
            }
            part.write(filePath + "/" + newFileName);
        }

        Company company = new Company(companyName, companyArea, companySize, companyType,
                companyBrief, companyState, companySort, 0, newFileName);
        CompanyDAO dao = new CompanyDAO();
        if (dao.save(company)) {
            redirectWithMessage(response, "企业信息添加成功");
        } else {
            redirectWithMessage(response, "企业信息添加失败，请检查数据库连接");
        }
    }

    private void redirectWithMessage(HttpServletResponse response, String message) throws IOException {
        String encodedMessage = URLEncoder.encode(message, StandardCharsets.UTF_8);
        response.sendRedirect("CompanyServlet?type=list&message=" + encodedMessage);
    }
}
