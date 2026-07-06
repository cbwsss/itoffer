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
<link href="css/base.css" type="text/css" rel="stylesheet">
<style type="text/css">
.page-main{width:1000px;margin:70px auto 20px;background:#fff;border:1px solid #ddd;padding:28px 34px;box-sizing:border-box;}
.page-main h2{font-size:22px;color:#1E9CAD;margin-bottom:18px;border-bottom:2px solid #1E9CAD;padding-bottom:10px;}
.page-main p{font-size:14px;color:#555;line-height:28px;}
</style>
</head>
<body>
<jsp:include page="top.jsp"></jsp:include>
<div class="page-main">
  <h2>网站统计</h2>
  <p>网站统计功能用于记录访问量、企业浏览量等信息。当前项目已实现企业详情浏览次数统计。</p>
</div>
<jsp:include page="/foot.jsp"></jsp:include>
</body>
</html>
