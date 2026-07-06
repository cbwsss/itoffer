package com.qst.itoffer.servlet;

import com.qst.itoffer.bean.Applicant;
import com.qst.itoffer.bean.ResumeBasicinfo;
import com.qst.itoffer.dao.ResumeDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

@WebServlet("/ResumeBasicinfoServlet")
public class ResumeBasicinfoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public ResumeBasicinfoServlet() {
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

        String type = request.getParameter("type");
        if ("select".equals(type)) {
            Applicant applicant = (Applicant) request.getSession().getAttribute("SESSION_APPLICANT");
            ResumeDAO dao = new ResumeDAO();
            ResumeBasicinfo basicinfo = dao.selectBasicinfoByApplicantID(applicant.getApplicantId());
            if (basicinfo.getBasicinfoId() != 0) {
                request.getSession().setAttribute("SESSION_RESUMEID", basicinfo.getBasicinfoId());
            } else {
                request.getSession().removeAttribute("SESSION_RESUMEID");
            }
            request.setAttribute("basicinfo", basicinfo);
            request.getRequestDispatcher("applicant/resume.jsp").forward(request, response);
        } else if ("add".equals(type)) {
            ResumeBasicinfo basicinfo = requestDataObj(request);
            Applicant applicant = (Applicant) request.getSession().getAttribute("SESSION_APPLICANT");
            ResumeDAO dao = new ResumeDAO();
            int basicinfoID = dao.add(basicinfo, applicant.getApplicantId());
            request.getSession().setAttribute("SESSION_RESUMEID", basicinfoID);
            response.sendRedirect("ResumeBasicinfoServlet?type=select");
        } else if ("updateSelect".equals(type)) {
            Applicant applicant = (Applicant) request.getSession().getAttribute("SESSION_APPLICANT");
            ResumeDAO dao = new ResumeDAO();
            ResumeBasicinfo basicinfo = dao.selectBasicinfoByApplicantID(applicant.getApplicantId());
            request.setAttribute("basicinfo", basicinfo);
            request.getRequestDispatcher("applicant/resumeBasicinfoUpdate.jsp").forward(request, response);
        } else if ("update".equals(type)) {
            ResumeBasicinfo basicinfo = requestDataObj(request);
            int basicinfoId = Integer.parseInt(request.getParameter("basicinfoId"));
            basicinfo.setBasicinfoId(basicinfoId);
            ResumeDAO dao = new ResumeDAO();
            dao.update(basicinfo);
            response.sendRedirect("ResumeBasicinfoServlet?type=select");
        }
    }

    private ResumeBasicinfo requestDataObj(HttpServletRequest request) {
        String realname = request.getParameter("realName");
        String gender = request.getParameter("gender");
        String birthday = request.getParameter("birthday");
        String currentLoc = request.getParameter("currentLoc");
        String residentLoc = request.getParameter("residentLoc");
        String telephone = request.getParameter("telephone");
        String email = request.getParameter("email");
        String jobIntension = request.getParameter("jobIntension");
        String jobExperience = request.getParameter("jobExperience");

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date birthdayDate = null;
        try {
            if (birthday != null && !"".equals(birthday)) {
                birthdayDate = sdf.parse(birthday);
            }
        } catch (ParseException e) {
            birthdayDate = null;
        }

        ResumeBasicinfo basicinfo = new ResumeBasicinfo(realname, gender, birthdayDate,
                currentLoc, residentLoc, telephone, email, jobIntension, jobExperience);
        basicinfo.setHeadShot("");
        return basicinfo;
    }
}
