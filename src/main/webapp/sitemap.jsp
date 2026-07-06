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
<link href="css/base.css" type="text/css" rel="stylesheet">
<style type="text/css">
.page-main{width:1000px;margin:70px auto 20px;background:#fff;border:1px solid #ddd;padding:28px 34px;box-sizing:border-box;}
.page-main h2{font-size:22px;color:#1E9CAD;margin-bottom:18px;border-bottom:2px solid #1E9CAD;padding-bottom:10px;}
.site-list li{line-height:32px;border-bottom:1px dashed #ddd;}
</style>
</head>
<body>
<jsp:include page="top.jsp"></jsp:include>
<div class="page-main">
  <h2>网站地图</h2>
  <ul class="site-list">
    <li><a href="index.jsp">首页</a></li>
    <li><a href="success.jsp">成功案例</a></li>
    <li><a href="about.jsp">关于锐聘</a></li>
    <li><a href="applicant_login.jsp">求职者登录</a></li>
    <li><a href="applicant_register.jsp">求职者注册</a></li>
  </ul>
</div>
<jsp:include page="/foot.jsp"></jsp:include>
</body>
</html>
