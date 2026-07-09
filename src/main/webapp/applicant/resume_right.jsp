<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.qst.itoffer.bean.ResumeBasicinfo,com.qst.itoffer.dao.ResumeDAO,com.qst.itoffer.dao.ResumeExtraDAO"%>
<%
int resumeId = 0;
String resumeIdParam = request.getParameter("resumeId");
if (resumeIdParam != null && !"".equals(resumeIdParam)) {
    resumeId = Integer.parseInt(resumeIdParam);
}

ResumeBasicinfo basicinfo = new ResumeBasicinfo();
boolean hasEducation = false;
boolean hasProject = false;
boolean hasAttachment = false;
boolean hasBasicInfo = false;
boolean hasPhoto = false;

if (resumeId != 0) {
    ResumeDAO resumeDAO = new ResumeDAO();
    ResumeExtraDAO extraDAO = new ResumeExtraDAO();
    basicinfo = resumeDAO.selectBasicinfoByID(resumeId);
    hasBasicInfo = basicinfo.getBasicinfoId() != 0;
    hasPhoto = basicinfo.getHeadShot() != null && !"".equals(basicinfo.getHeadShot());
    hasEducation = !extraDAO.listEducation(resumeId).isEmpty();
    hasProject = !extraDAO.listProject(resumeId).isEmpty();
    hasAttachment = !extraDAO.listAttachment(resumeId).isEmpty();
}

int completed = 0;
completed += hasBasicInfo ? 1 : 0;
completed += hasEducation ? 1 : 0;
completed += hasProject ? 1 : 0;
completed += hasPhoto ? 1 : 0;
completed += hasAttachment ? 1 : 0;
int percent = completed * 20;
%>
<!DOCTYPE html>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>我的简历 - ITOffer</title>
<link href="../css/base.css" type="text/css" rel="stylesheet">
<link href="../css/resume.css" type="text/css" rel="stylesheet">
</head>
<body>
<div class="it-aside" style="background-color: #f8f8f8">
  <div class="it-aside-fixed">
    <div id="resumeSavePreview">
      <div class="it-comment-btn">
        <a id="reviewResume" class="tn-button tn-corner-all tn-button-text-only tn-button-preview" href="ResumeBasicinfoServlet?type=preview" target="_parent" plugin="dialog">
          <span class="tn-button-text">简历预览</span>
        </a>
        <a id="saveResume" class="tn-button tn-corner-all tn-button-text-only tn-button-save" href="javascript:;">
          <span class="tn-button-text">保存简历</span>
        </a>
      </div>
    </div>

    <div id="resumeFull">
      <div class="tn-instructions tn-border-gray tn-border-bottom">
        <p class="tn-progress-text">
          <span class="tn-text-note">简历完整度</span><strong class="tn-action"><%=percent%>%</strong>
        </p>
        <div class="tn-progress-bar tn-widget-content tn-corner-all">
          <div class="tn-progress-bar-value tn-widget-header tn-corner-left tn-border-tbl" style="width: <%=percent%>%"></div>
        </div>
      </div>
      <div class="it-editdata-list">
        <ul>
          <li class="tn-editdata-bg"><a class="tn-button-text" target="_parent" href="ResumeBasicinfoServlet?type=select">基本信息</a> <span class="tn-icon <%=hasBasicInfo ? "it-icon-accept" : "it-icon-stop"%>"></span></li>
          <li class="tn-editdata-bg"><a class="tn-button-text" target="_parent" href="ResumeBasicinfoServlet?type=select#ResumesEducationExperience">教育经历</a> <span class="tn-icon <%=hasEducation ? "it-icon-accept" : "it-icon-stop"%>"></span></li>
          <li class="tn-editdata-bg"><a class="tn-button-text" target="_parent" href="ResumeBasicinfoServlet?type=select#ResumesProjectExperience">项目经验</a> <span class="tn-icon <%=hasProject ? "it-icon-accept" : "it-icon-stop"%>"></span></li>
          <li class="tn-editdata-bg"><a class="tn-button-text" target="_parent" href="applicant/resumeBasicInfoPicUpload.jsp">简历照片</a> <span class="tn-icon <%=hasPhoto ? "it-icon-accept" : "it-icon-stop"%>"></span></li>
          <li class="tn-editdata-bg"><a class="tn-button-text" target="_parent" href="ResumeBasicinfoServlet?type=select#ResumesAttachment">简历附件</a> <span class="tn-icon <%=hasAttachment ? "it-icon-accept" : "it-icon-stop"%>"></span></li>
        </ul>
      </div>
      <div class="it-list-aid">
        <span class="tn-action tn-action-text-icon"><span class="tn-icon it-icon-accept"></span>
          <span class="tn-action-text tn-text-note">已填写</span></span>
        <span class="tn-action tn-action-text-icon"><span class="tn-icon it-icon-stop"></span>
          <span class="tn-action-text tn-text-note">暂未填写</span></span>
      </div>
    </div>
  </div>
</div>
</body>
</html>
