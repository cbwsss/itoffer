<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme() + "://" + request.getServerName() + ":"
        + request.getServerPort() + path + "/";
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>简历填写向导 - ITOffer</title>
<base href="<%=basePath%>">
<link href="css/base.css" type="text/css" rel="stylesheet" />
<link href="css/resumeGuide.css" type="text/css" rel="stylesheet" />
</head>
<body>
    <jsp:include page="../top.jsp"></jsp:include>

    <div class="success_content">
        <div class="success_left">
            <div class=it-pageimg></div>
            <h3 align="center">操作成功！</h3>
        </div>
        <div class="success_right">
            <p class="green16">需要先填写简历，才能申请职位哦！</p>
            <p>快快选择以下任意一种方式完善简历，去申请心仪职位吧！</p>
            <p>
                <a href="ResumeBasicinfoServlet?type=select"><span class="tn-button">填写简历</span></a>
                <a href="index.jsp"><span class="tn-button">站点首页</span></a>
            </p>
        </div>
        <div class="clear"></div>
    </div>

    <jsp:include page="/foot.jsp"></jsp:include>
</body>
</html>
