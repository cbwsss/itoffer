<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" errorPage="/error.jsp"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme() + "://" + request.getServerName() + ":"
        + request.getServerPort() + path + "/";
%>
<!doctype html>
<html>
<head>
<meta charset="utf-8">
<title>简历预览 - ITOffer</title>
<base href="<%=basePath%>">
<link href="css/base.css?v=20260708f" type="text/css" rel="stylesheet">
<link href="css/resume.css?v=20260709a" type="text/css" rel="stylesheet">
</head>
<body class="account-page resume-preview-page">
<jsp:include page="../top.jsp"></jsp:include>

<main class="preview-shell">
  <section class="preview-toolbar">
    <div>
      <span>简历预览</span>
      <strong>${basicinfo.realName}</strong>
    </div>
    <a href="ResumeBasicinfoServlet?type=select">返回编辑</a>
  </section>

  <article class="preview-paper">
    <header class="preview-header">
      <div class="preview-profile">
        <h1>${basicinfo.realName}</h1>
        <p>${basicinfo.jobIntension}</p>
        <ul>
          <li>${basicinfo.gender}</li>
          <li>${basicinfo.jobExperience}</li>
          <li>${basicinfo.currentLoc}</li>
        </ul>
      </div>
      <div class="preview-avatar">
        <c:choose>
          <c:when test="${empty basicinfo.headShot}">
            <img src="applicant/images/anonymous.png" alt="默认头像">
          </c:when>
          <c:otherwise>
            <img src="applicant/images/${basicinfo.headShot}" alt="${basicinfo.realName}">
          </c:otherwise>
        </c:choose>
      </div>
    </header>

    <section class="preview-section">
      <h2>基本信息</h2>
      <div class="preview-info-grid">
        <p><span>手机</span>${basicinfo.telephone}</p>
        <p><span>邮箱</span>${basicinfo.email}</p>
        <p><span>出生日期</span>${basicinfo.birthday}</p>
        <p><span>户口所在地</span>${basicinfo.residentLoc}</p>
      </div>
    </section>

    <section class="preview-section">
      <h2>教育经历</h2>
      <c:choose>
        <c:when test="${empty educationList}">
          <p class="preview-empty">暂未填写教育经历。</p>
        </c:when>
        <c:otherwise>
          <c:forEach items="${educationList}" var="edu">
            <div class="preview-item">
              <h3>${edu.school}<span>${edu.studyTime}</span></h3>
              <p>${edu.degree} / ${edu.major}</p>
            </div>
          </c:forEach>
        </c:otherwise>
      </c:choose>
    </section>

    <section class="preview-section">
      <h2>项目经验</h2>
      <c:choose>
        <c:when test="${empty projectList}">
          <p class="preview-empty">暂未填写项目经验。</p>
        </c:when>
        <c:otherwise>
          <c:forEach items="${projectList}" var="project">
            <div class="preview-item">
              <h3>${project.projectName}<span>${project.projectTime}</span></h3>
              <p>${project.position}</p>
            </div>
          </c:forEach>
        </c:otherwise>
      </c:choose>
    </section>

    <section class="preview-section">
      <h2>简历附件</h2>
      <c:choose>
        <c:when test="${empty attachmentList}">
          <p class="preview-empty">暂未上传附件。</p>
        </c:when>
        <c:otherwise>
          <div class="preview-attachments">
            <c:forEach items="${attachmentList}" var="attachment">
              <a href="${attachment.filePath}" target="_blank">${attachment.fileName}</a>
            </c:forEach>
          </div>
        </c:otherwise>
      </c:choose>
    </section>
  </article>
</main>

<jsp:include page="/foot.jsp"></jsp:include>
</body>
</html>
