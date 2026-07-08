<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
String basePath = request.getScheme() + "://" + request.getServerName() + ":"
        + request.getServerPort() + request.getContextPath() + "/";
%>
<!doctype html>
<html>
<head>
<meta charset="utf-8">
<title>添加简历附件</title>
<base href="<%=basePath%>">
<link href="css/base.css" type="text/css" rel="stylesheet">
<link href="css/resume.css" type="text/css" rel="stylesheet">
</head>
<body>
<jsp:include page="../top.jsp"></jsp:include>
<div class="resume_con">
  <div class="resume_main">
    <div class="resume_left" style="width: 700px;">
      <div class="resume_title"><div style="float:left">添加简历附件</div></div>
      <div class="all_resume" style="text-align:center;">
        <form action="ResumeExtraServlet?type=addAttachment" method="post" enctype="multipart/form-data">
          <table width="520" border="0" cellpadding="6" cellspacing="1" bgcolor="#EEEEEE" style="margin:auto;">
            <tr><td width="120" align="right" bgcolor="#F8F8F8">选择文件：</td><td bgcolor="#F8F8F8"><input name="resumeFile" type="file" required></td></tr>
            <tr><td bgcolor="#F8F8F8"></td><td bgcolor="#F8F8F8"><input type="submit" class="btn" value="上传"> <a href="ResumeBasicinfoServlet?type=select">返回</a></td></tr>
          </table>
        </form>
      </div>
    </div>
  </div>
</div>
<jsp:include page="/foot.jsp"></jsp:include>
</body>
</html>
