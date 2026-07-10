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
<title>网站地图 - ITOffer</title>
<base href="<%=basePath%>">
<link href="css/base.css?v=20260710a" type="text/css" rel="stylesheet">
<link href="css/public.css?v=20260710a" type="text/css" rel="stylesheet">
</head>
<body class="public-page">
<jsp:include page="top.jsp"></jsp:include>
<main class="public-shell">
  <section class="public-hero">
    <div>
      <p class="public-eyebrow">Explore ITOffer</p>
      <h1>网站地图</h1>
      <p>快速找到职位、企业、求职服务和平台信息。</p>
    </div>
    <div class="public-hero-badge">Everything in One Place</div>
  </section>
  <section class="public-card">
    <h2>主要入口</h2>
    <ul class="public-list">
      <li><a href="index.jsp">首页</a></li>
      <li><a href="success.jsp">成功案例</a></li>
      <li><a href="about.jsp">关于锐聘</a></li>
      <li><a href="applicant_login.jsp">求职者登录</a></li>
      <li><a href="applicant_register.jsp">求职者注册</a></li>
      <li><a href="innovation.jsp">智能招聘</a></li>
    </ul>
  </section>
</main>
<jsp:include page="/foot.jsp"></jsp:include>
</body>
</html>
