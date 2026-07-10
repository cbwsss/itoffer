package com.qst.itoffer.servlet;

import com.qst.itoffer.dao.ResumeDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.util.Locale;

@WebServlet("/ResumePicUploadServlet")
@MultipartConfig(maxFileSize = 5 * 1024 * 1024, maxRequestSize = 5 * 1024 * 1024)
public class ResumePicUploadServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public ResumePicUploadServlet() {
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

        Part part = request.getPart("headShot");
        String fileName = part == null ? null : part.getSubmittedFileName();
        if (part == null || fileName == null || fileName.trim().isEmpty() || part.getSize() == 0
                || part.getSize() > 5 * 1024 * 1024) {
            response.sendRedirect("applicant/resumeBasicInfoPicUpload.jsp?uploadError=invalid");
            return;
        }
        int extensionStart = fileName.lastIndexOf('.');
        if (extensionStart < 0) {
            response.sendRedirect("applicant/resumeBasicInfoPicUpload.jsp?uploadError=invalid");
            return;
        }
        String extension = fileName.substring(extensionStart).toLowerCase(Locale.ROOT);
        if (!(".jpg".equals(extension) || ".jpeg".equals(extension) || ".png".equals(extension))) {
            response.sendRedirect("applicant/resumeBasicInfoPicUpload.jsp?uploadError=invalid");
            return;
        }
        String newFileName = System.currentTimeMillis() + extension;

        String filepath = getServletContext().getRealPath("/applicant/images");
        File f = new File(filepath);
        if (!f.exists()) {
            f.mkdirs();
        }
        part.write(filepath + "/" + newFileName);

        Object resumeIdValue = request.getSession().getAttribute("SESSION_RESUMEID");
        if (!(resumeIdValue instanceof Integer)) {
            response.sendRedirect("ResumeBasicinfoServlet?type=select");
            return;
        }
        int resumeID = (Integer) resumeIdValue;
        ResumeDAO dao = new ResumeDAO();
        dao.updateHeadShot(resumeID, newFileName);
        response.sendRedirect("ResumeBasicinfoServlet?type=select");
    }
}
