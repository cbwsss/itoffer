<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.Map"%>
<%
String basePath = request.getScheme() + "://" + request.getServerName() + ":"
        + request.getServerPort() + request.getContextPath() + "/";
Map<Integer, Integer> roleCount = (Map<Integer, Integer>) request.getAttribute("roleCount");
int normal = roleCount == null || roleCount.get(1) == null ? 0 : roleCount.get(1);
int companyAdmin = roleCount == null || roleCount.get(2) == null ? 0 : roleCount.get(2);
int systemAdmin = roleCount == null || roleCount.get(3) == null ? 0 : roleCount.get(3);
%>
<!doctype html>
<html>
<head>
<meta charset="utf-8">
<title>用户分类统计</title>
<base href="<%=basePath%>">
<link href="css/manageadmin.css" rel="stylesheet" type="text/css">
</head>
<body>
<div class="place"><span>位置：</span>
  <ul class="placeul"><li><a href="manage/index.html">首页</a></li><li>用户分类统计</li></ul>
</div>
<div class="rightinfo">
  <table class="imgtable">
    <thead><tr><th>用户分类</th><th>人数</th></tr></thead>
    <tbody>
      <tr height="50"><td>普通用户</td><td><%=normal%></td></tr>
      <tr height="50"><td>企业管理员</td><td><%=companyAdmin%></td></tr>
      <tr height="50"><td>系统管理员</td><td><%=systemAdmin%></td></tr>
      <tr height="50"><td>合计</td><td><%=normal + companyAdmin + systemAdmin%></td></tr>
    </tbody>
  </table>
</div>
</body>
</html>
