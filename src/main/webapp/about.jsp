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
<link href="css/base.css" type="text/css" rel="stylesheet">
<style type="text/css">
.page-main{width:1000px;margin:70px auto 20px;background:#fff;border:1px solid #ddd;padding:28px 34px;box-sizing:border-box;}
.page-main h2{font-size:22px;color:#1E9CAD;margin-bottom:18px;border-bottom:2px solid #1E9CAD;padding-bottom:10px;}
.about-box{overflow:hidden;}
.about-box img{float:right;width:300px;margin-left:30px;}
.about-box p{font-size:14px;color:#555;line-height:28px;text-indent:2em;margin-bottom:10px;}
</style>
</head>
<body>
<jsp:include page="top.jsp"></jsp:include>
<div class="page-main">
  <h2>关于锐聘</h2>
  <div class="about-box">
    <img src="images/it-about-img.png" alt="关于锐聘">
    <p>锐聘专注于为企业提供高效的人力资源解决方案，同时面向 IT 类技术人才推出快速、便捷的就业服务。</p>
    <p>平台围绕企业招聘需求和求职者就业需求，提供企业展示、职位发布、简历管理、在线申请等功能。</p>
    <p>通过信息化招聘服务，锐聘帮助企业提升招聘效率，也帮助求职者更快找到合适的 IT 岗位。</p>
  </div>
</div>
<jsp:include page="/foot.jsp"></jsp:include>
</body>
</html>
