package com.qst.itoffer.servlet;

import com.qst.itoffer.bean.ResumeAttachment;
import com.qst.itoffer.bean.ResumeEducation;
import com.qst.itoffer.bean.ResumeProject;
import com.qst.itoffer.dao.ResumeExtraDAO;
import com.qst.itoffer.util.TextEncodingUtil;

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
            education.setSchool(TextEncodingUtil.fixMojibake(request.getParameter("school")));
            education.setStudyTime(TextEncodingUtil.fixMojibake(request.getParameter("studyTime")));
            education.setDegree(TextEncodingUtil.fixMojibake(request.getParameter("degree")));
            education.setMajor(TextEncodingUtil.fixMojibake(request.getParameter("major")));
            dao.saveEducation(education);
        } else if ("addProject".equals(type)) {
            ResumeProject project = new ResumeProject();
            project.setBasicinfoId(basicinfoId);
            project.setProjectName(TextEncodingUtil.fixMojibake(request.getParameter("projectName")));
            project.setProjectTime(TextEncodingUtil.fixMojibake(request.getParameter("projectTime")));
            project.setPosition(TextEncodingUtil.fixMojibake(request.getParameter("position")));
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
                attachment.setFileName(TextEncodingUtil.fixMojibake(submittedFileName));
                attachment.setFilePath("upload/resumeAttachment/" + fileName);
                dao.saveAttachment(attachment);
            }
        } else if ("deleteEducation".equals(type)) {
            dao.deleteEducation(parseId(request.getParameter("id")), basicinfoId);
        } else if ("deleteProject".equals(type)) {
            dao.deleteProject(parseId(request.getParameter("id")), basicinfoId);
        } else if ("deleteAttachment".equals(type)) {
            int id = parseId(request.getParameter("id"));
            String filePath = dao.selectAttachmentFilePath(id, basicinfoId);
            dao.deleteAttachment(id, basicinfoId);
            deleteUploadedFile(filePath);
        }

        response.sendRedirect("ResumeBasicinfoServlet?type=select");
    }

    private int parseId(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private void deleteUploadedFile(String filePath) {
        if (filePath == null || filePath.indexOf("..") >= 0) {
            return;
        }
        String realPath = getServletContext().getRealPath("/" + filePath);
        if (realPath == null) {
            return;
        }
        File file = new File(realPath);
        if (file.isFile()) {
            file.delete();
        }
    }
}
