package com.qst.itoffer.servlet;

import com.qst.itoffer.bean.PageBean;
import com.qst.itoffer.bean.ResumeBasicinfo;
import com.qst.itoffer.dao.ResumeDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/ResumeServlet")
public class ResumeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        this.doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String type = request.getParameter("type");
        if ("list".equals(type)) {
            int pageNo = Integer.parseInt(request.getParameter("pageNo") == null
                    ? "1" : request.getParameter("pageNo"));
            ResumeDAO dao = new ResumeDAO();
            int recordCount = dao.getRecordCount();
            List<ResumeBasicinfo> list = dao.getPageList(pageNo, 10);

            PageBean<ResumeBasicinfo> pageBean = new PageBean<ResumeBasicinfo>();
            pageBean.setPageNo(pageNo);
            pageBean.setRecordCount(recordCount);
            pageBean.setPageData(list);

            request.setAttribute("pageBean", pageBean);
            request.getRequestDispatcher("manage/resumeList.jsp").forward(request, response);
        } else if ("select".equals(type)) {
            int resumeId = Integer.parseInt(request.getParameter("resumeId"));
            ResumeDAO dao = new ResumeDAO();
            ResumeBasicinfo resume = dao.selectBasicinfoByID(resumeId);
            request.setAttribute("resume", resume);
            request.getRequestDispatcher("manage/resumeView.jsp").forward(request, response);
        } else if ("audit".equals(type)) {
            int resumeId = Integer.parseInt(request.getParameter("resumeId"));
            int resumeState = Integer.parseInt(request.getParameter("resumeState"));
            ResumeDAO dao = new ResumeDAO();
            dao.updateResumeState(resumeId, resumeState);
            response.sendRedirect("ResumeServlet?type=list");
        }
    }
}
