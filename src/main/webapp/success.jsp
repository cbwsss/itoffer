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
<title>成功案例 - ITOffer</title>
<base href="<%=basePath%>">
<link href="css/base.css" type="text/css" rel="stylesheet">
<style type="text/css">
.page-main{width:1000px;margin:70px auto 20px;background:#fff;border:1px solid #ddd;padding:28px 34px;box-sizing:border-box;}
.page-main h2{font-size:22px;color:#1E9CAD;margin-bottom:18px;border-bottom:2px solid #1E9CAD;padding-bottom:10px;}
.case-list li{padding:16px 0;border-bottom:1px dashed #ddd;}
.case-list h3{font-size:16px;color:#333;margin-bottom:6px;}
.case-list p{color:#666;line-height:24px;}
</style>
</head>
<body>
<jsp:include page="top.jsp"></jsp:include>
<div class="page-main">
  <h2>成功案例</h2>
  <ul class="case-list">
    <li>
      <h3>凌志软件人才培养合作</h3>
      <p>通过岗前培训和企业定向推荐，为软件开发岗位输送匹配人才。</p>
    </li>
    <li>
      <h3>苏州大宇宙信息创造有限公司招聘服务</h3>
      <p>围绕企业岗位要求筛选求职者，提高招聘沟通和录用效率。</p>
    </li>
    <li>
      <h3>IT 技术岗位就业服务</h3>
      <p>为求职者提供职位浏览、在线申请、简历投递等一站式服务。</p>
    </li>
  </ul>
</div>
<jsp:include page="/foot.jsp"></jsp:include>
</body>
</html>
