<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
String basePath = request.getScheme() + "://" + request.getServerName() + ":"
        + request.getServerPort() + request.getContextPath() + "/";
%>
<!doctype html>
<html>
<head>
<meta charset="utf-8">
<title>添加教育经历</title>
<base href="<%=basePath%>">
<link href="css/base.css" type="text/css" rel="stylesheet">
<link href="css/resume.css" type="text/css" rel="stylesheet">
</head>
<body>
<jsp:include page="../top.jsp"></jsp:include>
<div class="resume_con">
  <div class="resume_main">
    <div class="resume_left" style="width: 700px;">
      <div class="resume_title"><div style="float:left">添加教育经历</div></div>
      <div class="all_resume" style="text-align:center;">
        <form action="ResumeExtraServlet?type=addEducation" method="post">
          <table width="520" border="0" cellpadding="6" cellspacing="1" bgcolor="#EEEEEE" style="margin:auto;">
            <tr><td width="120" align="right" bgcolor="#F8F8F8">毕业院校：</td><td bgcolor="#F8F8F8"><input name="school" required class="dfinput"></td></tr>
            <tr><td align="right" bgcolor="#F8F8F8">就读时间：</td><td bgcolor="#F8F8F8"><input name="studyTime" placeholder="例如：2022/09-2026/06" class="dfinput"></td></tr>
            <tr><td align="right" bgcolor="#F8F8F8">学历：</td><td bgcolor="#F8F8F8"><input name="degree" class="dfinput"></td></tr>
            <tr><td align="right" bgcolor="#F8F8F8">专业：</td><td bgcolor="#F8F8F8"><input name="major" class="dfinput"></td></tr>
            <tr><td bgcolor="#F8F8F8"></td><td bgcolor="#F8F8F8"><input type="submit" class="btn" value="保存"> <a href="ResumeBasicinfoServlet?type=select">返回</a></td></tr>
          </table>
        </form>
      </div>
    </div>
  </div>
</div>
<jsp:include page="/foot.jsp"></jsp:include>
</body>
</html>
