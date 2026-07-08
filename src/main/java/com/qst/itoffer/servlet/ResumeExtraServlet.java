package com.qst.itoffer.servlet;

import com.qst.itoffer.bean.ResumeAttachment;
import com.qst.itoffer.bean.ResumeEducation;
import com.qst.itoffer.bean.ResumeProject;
import com.qst.itoffer.dao.ResumeExtraDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import java.io.File;
import java.io.IOException;

@WebServlet("/ResumeExtraServlet")
@MultipartConfig
public class ResumeExtraServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        this.doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        Object resumeIdValue = request.getSession().getAttribute("SESSION_RESUMEID");
        if (!(resumeIdValue instanceof Integer)) {
            response.sendRedirect("ResumeBasicinfoServlet?type=select");
            return;
        }

        int basicinfoId = (Integer) resumeIdValue;
        String type = request.getParameter("type");
        ResumeExtraDAO dao = new ResumeExtraDAO();

        if ("addEducation".equals(type)) {
            ResumeEducation education = new ResumeEducation();
            education.setBasicinfoId(basicinfoId);
            education.setSchool(request.getParameter("school"));
            education.setStudyTime(request.getParameter("studyTime"));
            education.setDegree(request.getParameter("degree"));
            education.setMajor(request.getParameter("major"));
            dao.saveEducation(education);
        } else if ("addProject".equals(type)) {
            ResumeProject project = new ResumeProject();
            project.setBasicinfoId(basicinfoId);
            project.setProjectName(request.getParameter("projectName"));
            project.setProjectTime(request.getParameter("projectTime"));
            project.setPosition(request.getParameter("position"));
            dao.saveProject(project);
        } else if ("addAttachment".equals(type)) {
            Part part = request.getPart("resumeFile");
            String submittedFileName = part.getSubmittedFileName();
            if (submittedFileName != null && !"".equals(submittedFileName)) {
                String fileName = System.currentTimeMillis()
                        + submittedFileName.substring(submittedFileName.lastIndexOf("."));
                String dirPath = getServletContext().getRealPath("/") + "upload/resumeAttachment";
                File dir = new File(dirPath);
                if (!dir.exists()) {
                    dir.mkdirs();
                }
                part.write(dirPath + "/" + fileName);

                ResumeAttachment attachment = new ResumeAttachment();
                attachment.setBasicinfoId(basicinfoId);
                attachment.setFileName(submittedFileName);
                attachment.setFilePath("upload/resumeAttachment/" + fileName);
                dao.saveAttachment(attachment);
            }
        }

        response.sendRedirect("ResumeBasicinfoServlet?type=select");
    }
}
