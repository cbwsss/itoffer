<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" errorPage="/error.jsp"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%
response.setHeader("Cache-Control", "no-store, no-cache, must-revalidate, max-age=0");
response.setHeader("Pragma", "no-cache");
response.setDateHeader("Expires", 0);
String path = request.getContextPath();
String basePath = request.getScheme() + "://"
        + request.getServerName() + ":" + request.getServerPort()
        + path + "/";
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>ITOffer - 校园招聘与IT职位</title>
<base href="<%=basePath%>">
<meta name="renderer" content="ie-stand">
<link href="css/base.css?v=20260710b" type="text/css" rel="stylesheet"/>
<link href="css/index.css?v=20260709a" type="text/css" rel="stylesheet"/>
</head>
<body class="tn-page-bg">
    <jsp:include page="top.jsp"></jsp:include>
    <jsp:include page="CompanyServlet">
        <jsp:param value="pageList" name="type"/>
        <jsp:param value="${param.pageNo}" name="pageNo"/>
        <jsp:param value="${param.keyword}" name="keyword"/>
    </jsp:include>
    <jsp:include page="/foot.jsp"></jsp:include>
    <script src="js/boss-home.js?v=20260709a"></script>
</body>
</html>
