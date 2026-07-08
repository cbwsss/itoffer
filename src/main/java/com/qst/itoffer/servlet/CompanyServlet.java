package com.qst.itoffer.servlet;

import com.qst.itoffer.bean.Company;
import com.qst.itoffer.bean.CompanyPageBean;
import com.qst.itoffer.dao.CompanyDAO;

import java.io.File;
import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

@WebServlet("/CompanyServlet")
@MultipartConfig
public class CompanyServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        this.doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String type = request.getParameter("type");
        CompanyDAO dao = new CompanyDAO();
        if ("list".equals(type)) {
            CompanyPageBean pagination = new CompanyPageBean();
            pagination.setPageSize(10);
            String pageNo = request.getParameter("pageNo");
            if (pageNo != null && !pageNo.isEmpty()) {
                pagination.setPageNo(Integer.parseInt(pageNo));
            }
            List<Company> list = pagination.getPageData();
            request.setAttribute("list", list);
            request.setAttribute("pagination", pagination);
            request.getRequestDispatcher("manage/companyList.jsp").forward(request, response);
        } else if ("updateSelect".equals(type)) {
            int companyId = Integer.parseInt(request.getParameter("companyId"));
            Company company = dao.selectById(companyId);
            request.setAttribute("company", company);
            request.getRequestDispatcher("manage/companyUpdate.jsp").forward(request, response);
        } else if ("update".equals(type)) {
            int companyId = Integer.parseInt(request.getParameter("companyId"));
            String companyName = request.getParameter("companyName");
            String companyArea = request.getParameter("companyArea");
            String companySize = request.getParameter("companySize");
            String companyType = request.getParameter("companyType");
            String companyBrief = request.getParameter("companyBrief");
            int companyState = (request.getParameter("companyState") == null)
                    ? 1 : Integer.parseInt(request.getParameter("companyState"));
            int companySort = (request.getParameter("companySort") == null || request.getParameter("companySort").isEmpty())
                    ? 0 : Integer.parseInt(request.getParameter("companySort"));
            int companyViewnum = (request.getParameter("companyViewnum") == null || request.getParameter("companyViewnum").isEmpty())
                    ? 0 : Integer.parseInt(request.getParameter("companyViewnum"));
            String companyOldPic = request.getParameter("companyOldPic");
            Part part = request.getPart("companyPic");
            String fileName = part.getSubmittedFileName();

            if (!"".equals(fileName)) {
                fileName = System.currentTimeMillis() + fileName.substring(fileName.lastIndexOf("."));
                String filepath = getServletContext().getRealPath("/") + "upload/companyPic";
                File f = new File(filepath);
                if (!f.exists()) {
                    f.mkdirs();
                }
                part.write(filepath + "/" + fileName);
            } else {
                fileName = companyOldPic;
            }

            Company company = new Company(companyId, companyName, companyArea, companySize, companyType,
                    companyBrief, companyState, companySort, companyViewnum, fileName);
            dao.update(company);
            response.sendRedirect("CompanyServlet?type=list");
        } else if ("deleteSelect".equals(type)) {
            int companyId = Integer.parseInt(request.getParameter("companyId"));
            dao.delete(companyId);
            response.sendRedirect("CompanyServlet?type=list");
        } else if ("audit".equals(type)) {
            int companyId = Integer.parseInt(request.getParameter("companyId"));
            int companyState = Integer.parseInt(request.getParameter("companyState"));
            dao.updateCompanyState(companyId, companyState);
            response.sendRedirect("CompanyServlet?type=list");
        } else if ("pageList".equals(type)) {
            String pageNo = request.getParameter("pageNo");
            if (pageNo == null || "".equals(pageNo)) {
                pageNo = "1";
            }
            CompanyPageBean pagination = new CompanyPageBean(6, Integer.parseInt(pageNo));
            pagination.setKeyword(request.getParameter("keyword"));
            request.setAttribute("pagination", pagination);
            request.getRequestDispatcher("include_companyList.jsp").include(request, response);
        }
    }
}
