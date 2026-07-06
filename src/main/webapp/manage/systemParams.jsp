<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
String basePath = request.getScheme() + "://" + request.getServerName() + ":"
        + request.getServerPort() + request.getContextPath() + "/";
%>
<!doctype html>
<html>
<head>
<meta charset="utf-8">
<title>系统参数</title>
<base href="<%=basePath%>">
<link href="css/manageadmin.css" rel="stylesheet" type="text/css">
</head>
<body>
<div class="place"><span>位置：</span>
  <ul class="placeul"><li><a href="manage/index.html">首页</a></li><li>系统参数</li></ul>
</div>
<div class="rightinfo">
  <table class="imgtable">
    <thead><tr><th>参数名称</th><th>参数值</th></tr></thead>
    <tbody>
      <tr height="50"><td>系统名称</td><td>Q-ITOffer 锐聘网站后台管理系统</td></tr>
      <tr height="50"><td>前台首页</td><td><a href="index.jsp" target="_blank">index.jsp</a></td></tr>
      <tr height="50"><td>后台首页</td><td>manage/main.jsp</td></tr>
      <tr height="50"><td>企业默认审核状态</td><td>1 - 招聘中/通过</td></tr>
      <tr height="50"><td>简历默认审核状态</td><td>1 - 待审核</td></tr>
    </tbody>
  </table>
</div>
</body>
</html>
