<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" errorPage="/error.jsp"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme() + "://" + request.getServerName() + ":"
        + request.getServerPort() + path + "/";
%>
<!DOCTYPE html>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>关于锐聘 - ITOffer</title>
<base href="<%=basePath%>">
<link href="css/base.css?v=20260710a" type="text/css" rel="stylesheet">
<link href="css/public.css?v=20260710a" type="text/css" rel="stylesheet">
</head>
<body class="public-page">
<jsp:include page="top.jsp"></jsp:include>
<main class="public-shell">
  <section class="public-hero">
    <div>
      <p class="public-eyebrow">ITOffer Platform</p>
      <h1>关于锐聘</h1>
      <p>连接企业招聘需求与 IT 技术人才，让求职和招聘更高效。</p>
    </div>
    <div class="public-hero-badge">Better Match · Better Future</div>
  </section>
  <section class="public-card">
    <h2>平台简介</h2>
    <p>锐聘专注于为企业提供高效的人力资源解决方案，同时面向 IT 类技术人才推出快速、便捷的就业服务。</p>
    <p>平台围绕企业招聘需求和求职者就业需求，提供企业展示、职位发布、简历管理、在线申请等功能。</p>
    <p>通过信息化招聘服务，锐聘帮助企业提升招聘效率，也帮助求职者更快找到合适的 IT 岗位。</p>
  </section>
  <section class="public-grid">
    <article class="public-card public-feature">
      <h3>企业招聘</h3>
      <p>发布岗位、展示企业信息，快速找到匹配人才。</p>
    </article>
    <article class="public-card public-feature">
      <h3>求职服务</h3>
      <p>完善简历、浏览职位，在线完成岗位申请。</p>
    </article>
    <article class="public-card public-feature">
      <h3>智能辅助</h3>
      <p>结合简历和职位数据，帮助用户发现更合适的方向。</p>
    </article>
  </section>
</main>
<jsp:include page="/foot.jsp"></jsp:include>
</body>
</html>
