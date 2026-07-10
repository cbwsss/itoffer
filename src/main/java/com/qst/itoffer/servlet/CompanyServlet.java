package com.qst.itoffer.servlet;

import com.qst.itoffer.bean.Company;
import com.qst.itoffer.bean.CompanyPageBean;
import com.qst.itoffer.dao.CompanyDAO;

import java.io.File;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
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
            request.setAttribute("message", request.getParameter("message"));
            request.getRequestDispatcher("manage/companyList.jsp").forward(request, response);
        } else if ("updateSelect".equals(type)) {
            int companyId = parseInt(request.getParameter("companyId"), 0);
            if (companyId <= 0) {
                redirectWithMessage(response, "企业编号无效");
                return;
            }
            Company company = dao.selectById(companyId);
            if (company == null || company.getCompanyId() <= 0) {
                redirectWithMessage(response, "未找到要修改的企业");
                return;
            }
            request.setAttribute("company", company);
            request.getRequestDispatcher("manage/companyUpdate.jsp").forward(request, response);
        } else if ("update".equals(type)) {
            int companyId = parseInt(request.getParameter("companyId"), 0);
            String companyName = request.getParameter("companyName");
            String companyArea = request.getParameter("companyArea");
            String companySize = request.getParameter("companySize");
            String companyType = request.getParameter("companyType");
            String companyBrief = request.getParameter("companyBrief");
            int companyState = parseInt(request.getParameter("companyState"), 1);
            int companySort = parseInt(request.getParameter("companySort"), 0);
            int companyViewnum = parseInt(request.getParameter("companyViewnum"), 0);
            String companyOldPic = request.getParameter("companyOldPic");
            Part part = request.getPart("companyPic");
            String fileName = part == null ? null : part.getSubmittedFileName();

            if (companyId <= 0 || isBlank(companyName) || isBlank(companyArea)
                    || isBlank(companySize) || isBlank(companyType)) {
                redirectWithMessage(response, "企业名称、所在地、规模和性质不能为空");
                return;
            }

            if (fileName != null && !fileName.trim().isEmpty()) {
                int extensionIndex = fileName.lastIndexOf('.');
                String extension = extensionIndex >= 0 ? fileName.substring(extensionIndex) : "";
                fileName = System.currentTimeMillis() + extension;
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
            redirectWithMessage(response, dao.update(company) ? "企业信息修改成功" : "企业信息修改失败，请检查数据库连接");
        } else if ("deleteSelect".equals(type)) {
            int companyId = parseInt(request.getParameter("companyId"), 0);
            if (companyId <= 0) {
                redirectWithMessage(response, "企业编号无效");
                return;
            }
            redirectWithMessage(response, dao.delete(companyId) ? "企业及其关联职位、投递记录已删除" : "企业删除失败，请检查关联数据和数据库连接");
        } else if ("audit".equals(type)) {
            int companyId = parseInt(request.getParameter("companyId"), 0);
            int companyState = parseInt(request.getParameter("companyState"), 0);
            redirectWithMessage(response, dao.updateCompanyState(companyId, companyState) ? "企业状态更新成功" : "企业状态更新失败");
        } else if ("pageList".equals(type)) {
            response.setHeader("Cache-Control", "no-store, no-cache, must-revalidate, max-age=0");
            response.setHeader("Pragma", "no-cache");
            response.setDateHeader("Expires", 0);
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
        response.sendRedirect("CompanyServlet?type=list&message=" + encodedMessage);
    }
}
