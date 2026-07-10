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
<title>网站统计 - ITOffer</title>
<base href="<%=basePath%>">
<link href="css/base.css?v=20260710a" type="text/css" rel="stylesheet">
<link href="css/public.css?v=20260710a" type="text/css" rel="stylesheet">
</head>
<body class="public-page">
<jsp:include page="top.jsp"></jsp:include>
<main class="public-shell">
  <section class="public-hero">
    <div>
      <p class="public-eyebrow">ITOffer Insights</p>
      <h1>网站统计</h1>
      <p>用清晰的数据了解平台内容与招聘服务的运行情况。</p>
    </div>
    <div class="public-hero-badge">Data in Motion</div>
  </section>
  <section class="public-stat-grid">
    <article class="public-stat"><strong>4</strong><span>核心服务模块</span></article>
    <article class="public-stat"><strong>3</strong><span>平台合作入口</span></article>
    <article class="public-stat"><strong>1</strong><span>企业浏览统计</span></article>
    <article class="public-stat"><strong>24/7</strong><span>在线访问服务</span></article>
  </section>
  <section class="public-card">
    <h2>统计说明</h2>
    <p>网站统计功能用于记录访问量、企业浏览量等信息。当前项目已实现企业详情浏览次数统计，后续可继续扩展职位、投递和访问趋势分析。</p>
  </section>
</main>
<jsp:include page="/foot.jsp"></jsp:include>
</body>
</html>
