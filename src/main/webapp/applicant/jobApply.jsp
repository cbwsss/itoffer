<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme() + "://" + request.getServerName() + ":"
        + request.getServerPort() + path + "/";
%>
<!DOCTYPE html>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>我的申请 - ITOffer</title>
<base href="<%=basePath%>">
<link href="css/base.css?v=20260708f" rel="stylesheet" type="text/css">
<link href="css/myapplys.css?v=20260708f" rel="stylesheet" type="text/css">
</head>
<body class="account-page apply-page">
<jsp:include page="../top.jsp"></jsp:include>

<main class="account-shell apply-shell">
  <section class="account-hero apply-hero">
    <div>
      <p class="eyebrow">ITOffer Applications</p>
      <h1>我的申请</h1>
      <p>集中查看所有投递记录、岗位详情和当前进度，及时跟进面试通知。</p>
    </div>
    <div class="hero-actions">
      <a class="outline-btn" href="ResumeBasicinfoServlet?type=select">完善简历</a>
      <a class="primary-btn" href="index.jsp">继续找职位</a>
    </div>
  </section>

  <nav class="account-tabs" aria-label="个人中心导航">
    <a href="ResumeBasicinfoServlet?type=select">我的简历</a>
    <a class="active" href="JobApplyServlet?type=myapply">我的申请</a>
  </nav>

  <section class="apply-card">
    <div class="apply-card-head">
      <div>
        <span class="section-kicker">Pipeline</span>
        <h2>投递进度</h2>
      </div>
      <p>申请后可进入审核，企业通过后会发送通知。</p>
    </div>

    <div class="apply-list">
      <c:choose>
        <c:when test="${empty requestScope.jobList}">
          <div class="empty-state">暂时没有申请记录，去首页筛选适合的职位并立即投递。</div>
        </c:when>
        <c:otherwise>
          <c:forEach items="${requestScope.jobList}" var="apply">
            <article class="apply-row">
              <div class="apply-company">
                <a href="CompanyViewServlet?type=select&id=${apply.job.company.companyId}" target="_blank">
                  ${apply.job.company.companyName}
                </a>
                <span>企业主页</span>
              </div>
              <div class="apply-job">
                <a href="JobServlet?type=select&jobid=${apply.job.jobId}" target="_blank">
                  ${apply.job.jobName}
                </a>
                <p>点击查看职位详情和岗位要求</p>
              </div>
              <div class="apply-status">
                <c:choose>
                  <c:when test="${apply.applyState == 1}">
                    <span class="status-label">已申请</span>
                    <div class="status-steps step-1"><i></i></div>
                  </c:when>
                  <c:when test="${apply.applyState == 2}">
                    <span class="status-label">审核中</span>
                    <div class="status-steps step-2"><i></i></div>
                  </c:when>
                  <c:when test="${apply.applyState == 3}">
                    <span class="status-label">已通知</span>
                    <div class="status-steps step-3"><i></i></div>
                  </c:when>
                  <c:otherwise>
                    <span class="status-label">处理中</span>
                    <div class="status-steps step-1"><i></i></div>
                  </c:otherwise>
                </c:choose>
                <div class="status-text"><span>申请</span><span>审核</span><span>通知</span></div>
              </div>
            </article>
          </c:forEach>
        </c:otherwise>
      </c:choose>
    </div>
  </section>
</main>

<jsp:include page="/foot.jsp"></jsp:include>
</body>
</html>
