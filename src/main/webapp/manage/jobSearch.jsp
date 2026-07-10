<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
String basePath = request.getScheme() + "://" + request.getServerName() + ":"
        + request.getServerPort() + request.getContextPath() + "/";
%>
<!doctype html>
<html>
<head>
<meta charset="utf-8">
<title>职位搜索</title>
<base href="<%=basePath%>"/>
<link href="css/manageadmin.css" rel="stylesheet" type="text/css" />
</head>
<body>
<form action="JobServlet" method="post">
<ul class="seachform">
  <li>
    <div class="vocation">
      所属企业：
      <c:choose>
      <c:when test="${requestScope.scopedCompanyId > 0}">
        <c:forEach items="${requestScope.companylist}" var="company">
        <span style="display:inline-block;padding:7px 12px;background:#eef5f8;color:#526d7c;">${company.companyName}</span>
        <input type="hidden" name="companyId" value="${company.companyId}"/>
        </c:forEach>
      </c:when>
      <c:otherwise>
      <select class="select3" name="companyId">
        <option value="0">全部企业</option>
        <c:forEach items="${requestScope.companylist}" var="company">
        <option value="${company.companyId}">${company.companyName}</option>
        </c:forEach>
      </select>
      </c:otherwise>
      </c:choose>
    </div>
  </li>
  <li>
    职位名称：<input type="text" class="scinput" name="jobName"/>
  </li>
  <li>
    <input type="hidden" name="type" value="query"/>
    <input name="" type="submit" class="scbtn" value="查询"/>
  </li>
</ul>
</form>
</body>
</html>
