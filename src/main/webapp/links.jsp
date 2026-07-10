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
<title>友情链接 - ITOffer</title>
<base href="<%=basePath%>">
<link href="css/base.css?v=20260710a" type="text/css" rel="stylesheet">
<link href="css/public.css?v=20260710a" type="text/css" rel="stylesheet">
</head>
<body class="public-page">
<jsp:include page="top.jsp"></jsp:include>
<main class="public-shell">
  <section class="public-hero">
    <div>
      <p class="public-eyebrow">ITOffer Network</p>
      <h1>友情链接</h1>
      <p>访问合作伙伴与 ITOffer 相关服务入口。</p>
    </div>
    <div class="public-hero-badge">Trusted Partners</div>
  </section>
  <section class="public-link-grid">
    <article class="public-link-card">
      <h3><a href="https://www.itshixun.com" target="_blank" rel="noopener">青软实训</a></h3>
      <p>面向 IT 技术人才的实训与就业服务平台。</p>
      <a href="https://www.itshixun.com" target="_blank" rel="noopener">访问平台 →</a>
    </article>
    <article class="public-link-card">
      <h3><a href="index.jsp">ITOffer</a></h3>
      <p>返回 ITOffer 首页，浏览职位与企业信息。</p>
      <a href="index.jsp">进入首页 →</a>
    </article>
    <article class="public-link-card">
      <h3><a href="success.jsp">成功案例</a></h3>
      <p>了解平台服务和人才招聘合作案例。</p>
      <a href="success.jsp">查看案例 →</a>
    </article>
  </section>
</main>
<jsp:include page="/foot.jsp"></jsp:include>
</body>
</html>
