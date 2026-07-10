<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" errorPage="/error.jsp"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page import="java.util.List" %>
<%
String path = request.getContextPath();
String basePath = request.getScheme() + "://" + request.getServerName() + ":"
        + request.getServerPort() + path + "/";
%>
<!DOCTYPE html>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>我的简历 - ITOffer</title>
<base href="<%=basePath%>">
<link href="css/base.css?v=20260708f" type="text/css" rel="stylesheet">
<link href="css/resume.css?v=20260709a" type="text/css" rel="stylesheet">
</head>
<body class="account-page resume-page">
<jsp:include page="../top.jsp"></jsp:include>
<jsp:useBean id="basicinfo" class="com.qst.itoffer.bean.ResumeBasicinfo" scope="request"></jsp:useBean>
<%
boolean resumeHasBasicInfo = basicinfo.getBasicinfoId() != 0;
boolean resumeHasPhoto = basicinfo.getHeadShot() != null && !"".equals(basicinfo.getHeadShot());
Object educationValue = request.getAttribute("educationList");
Object projectValue = request.getAttribute("projectList");
Object attachmentValue = request.getAttribute("attachmentList");
boolean resumeHasEducation = educationValue instanceof List && !((List<?>) educationValue).isEmpty();
boolean resumeHasProject = projectValue instanceof List && !((List<?>) projectValue).isEmpty();
boolean resumeHasAttachment = attachmentValue instanceof List && !((List<?>) attachmentValue).isEmpty();
int resumePercent = (resumeHasBasicInfo ? 1 : 0) + (resumeHasEducation ? 1 : 0)
    + (resumeHasProject ? 1 : 0) + (resumeHasPhoto ? 1 : 0) + (resumeHasAttachment ? 1 : 0);
resumePercent *= 20;
%>

<main class="account-shell">
  <section class="account-hero resume-hero">
    <div>
      <p class="eyebrow">ITOffer Resume</p>
      <h1>我的简历</h1>
      <p>完善基础信息、教育经历、项目经验和附件，让职位推荐更准确。</p>
    </div>
    <div class="hero-actions">
      <a class="outline-btn" href="JobApplyServlet?type=myapply">查看申请</a>
      <a class="primary-btn" href="ResumeBasicinfoServlet?type=preview" target="_blank">预览简历</a>
    </div>
  </section>

  <nav class="account-tabs" aria-label="个人中心导航">
    <a class="active" href="ResumeBasicinfoServlet?type=select">我的简历</a>
    <a href="JobApplyServlet?type=myapply">我的申请</a>
  </nav>

  <section class="resume-dashboard">
    <div class="resume-content">
      <section id="basic" class="resume-section">
        <div class="section-head">
          <div>
            <span class="section-kicker">Profile</span>
            <h2>基本信息</h2>
          </div>
          <c:choose>
            <c:when test="${empty sessionScope.SESSION_RESUMEID}">
              <a class="text-action" href="applicant/resumeBasicInfoAdd.jsp">添加</a>
            </c:when>
            <c:otherwise>
              <a class="text-action" href="ResumeBasicinfoServlet?type=updateSelect">修改</a>
            </c:otherwise>
          </c:choose>
        </div>

        <div class="profile-grid">
          <div class="info-grid">
            <div class="info-item"><span>姓名</span><strong>${basicinfo.realName}</strong></div>
            <div class="info-item"><span>性别</span><strong>${basicinfo.gender}</strong></div>
            <div class="info-item"><span>出生日期</span><strong>${basicinfo.birthday}</strong></div>
            <div class="info-item"><span>当前所在地</span><strong>${basicinfo.currentLoc}</strong></div>
            <div class="info-item"><span>户口所在地</span><strong>${basicinfo.residentLoc}</strong></div>
            <div class="info-item"><span>手机</span><strong>${basicinfo.telephone}</strong></div>
            <div class="info-item"><span>邮箱</span><strong>${basicinfo.email}</strong></div>
            <div class="info-item"><span>求职意向</span><strong>${basicinfo.jobIntension}</strong></div>
            <div class="info-item wide"><span>工作经验</span><strong>${basicinfo.jobExperience}</strong></div>
          </div>

          <aside class="profile-card">
            <div class="avatar-frame">
              <c:choose>
                <c:when test="${empty basicinfo.headShot}">
                  <img src="applicant/images/anonymous.png" alt="默认头像">
                </c:when>
                <c:otherwise>
                  <img src="applicant/images/${basicinfo.headShot}" alt="${basicinfo.realName}">
                </c:otherwise>
              </c:choose>
            </div>
            <h3>${basicinfo.realName}</h3>
            <p>${basicinfo.jobIntension}</p>
            <a class="outline-btn compact" href="applicant/resumeBasicInfoPicUpload.jsp">更换照片</a>
          </aside>
        </div>
      </section>

      <section id="education" class="resume-section">
        <div class="section-head">
          <div>
            <span class="section-kicker">Education</span>
            <h2>教育经历</h2>
          </div>
          <a class="text-action" href="applicant/resumeEducationAdd.jsp">添加</a>
        </div>
        <div class="modern-table education-table">
          <div class="table-row table-header">
            <span>毕业院校</span><span>就读时间</span><span>学历</span><span>专业</span>
            <span>操作</span>
          </div>
          <c:forEach items="${requestScope.educationList}" var="edu">
            <div class="table-row">
              <span>${edu.school}</span><span>${edu.studyTime}</span><span>${edu.degree}</span><span>${edu.major}</span>
              <span><a class="row-delete" href="ResumeExtraServlet?type=deleteEducation&id=${edu.id}" onclick="return confirm('确定删除这条教育经历吗？');">删除</a></span>
            </div>
          </c:forEach>
        </div>
      </section>

      <section id="project" class="resume-section">
        <div class="section-head">
          <div>
            <span class="section-kicker">Project</span>
            <h2>项目经验</h2>
          </div>
          <a class="text-action" href="applicant/resumeProjectAdd.jsp">添加</a>
        </div>
        <div class="modern-table project-table">
          <div class="table-row table-header">
            <span>项目名称</span><span>参与时间</span><span>担任职位</span>
            <span>操作</span>
          </div>
          <c:forEach items="${requestScope.projectList}" var="project">
            <div class="table-row">
              <span>${project.projectName}</span><span>${project.projectTime}</span><span>${project.position}</span>
              <span><a class="row-delete" href="ResumeExtraServlet?type=deleteProject&id=${project.id}" onclick="return confirm('确定删除这条项目经验吗？');">删除</a></span>
            </div>
          </c:forEach>
        </div>
      </section>

      <section id="attachment" class="resume-section">
        <div class="section-head">
          <div>
            <span class="section-kicker">Attachment</span>
            <h2>简历附件</h2>
          </div>
          <a class="text-action" href="applicant/resumeAttachmentAdd.jsp">添加</a>
        </div>
        <c:choose>
          <c:when test="${empty requestScope.attachmentList}">
            <div class="empty-state">暂无附件，可上传 PDF 或作品集增强简历完整度。</div>
          </c:when>
          <c:otherwise>
            <div class="attachment-list">
              <c:forEach items="${requestScope.attachmentList}" var="attachment">
                <span class="attachment-item">
                  <a href="${attachment.filePath}" target="_blank">${attachment.fileName}</a>
                  <a class="row-delete" href="ResumeExtraServlet?type=deleteAttachment&id=${attachment.id}" onclick="return confirm('确定删除这个附件吗？');">删除</a>
                </span>
              </c:forEach>
            </div>
          </c:otherwise>
        </c:choose>
      </section>
    </div>

    <aside class="account-side">
      <div class="side-card">
        <h2>简历完成度</h2>
        <div class="score-ring" style="--score: <%=resumePercent%>%"><%=resumePercent%>%</div>
        <div class="progress-track"><span style="width: <%=resumePercent%>%"></span></div>
        <p>补充照片、项目经历和附件后，系统会给出更精准的岗位推荐。</p>
      </div>
      <div class="side-card">
        <h2>求职工具</h2>
        <a href="ResumeBasicinfoServlet?type=preview" target="_blank">简历预览</a>
        <a href="JobApplyServlet?type=myapply">投递记录</a>
        <a href="innovation.jsp">智能招聘</a>
      </div>
    </aside>
  </section>
</main>

<jsp:include page="/foot.jsp"></jsp:include>
</body>
</html>
