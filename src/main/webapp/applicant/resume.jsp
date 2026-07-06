<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" errorPage="/error.jsp"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme() + "://" + request.getServerName() + ":"
        + request.getServerPort() + path + "/";
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>我的简历 - ITOffer</title>
<base href="<%=basePath%>">
<link href="css/base.css" type="text/css" rel="stylesheet"/>
<link href="css/resume.css" type="text/css" rel="stylesheet"/>
</head>
<body>
    <jsp:include page="../top.jsp"></jsp:include>
    <jsp:useBean id="basicinfo" class="com.qst.itoffer.bean.ResumeBasicinfo" scope="request"></jsp:useBean>

    <div class="resume_con">
        <div class="user_operate">
            <ul style="float: left">
                <li><a href="ResumeBasicinfoServlet?type=select">我的简历</a></li>
                <li class="tn-tabs-selected"><a href="JobApplyServlet?type=myapply">我的申请</a></li>
            </ul>
            <div class="clear"></div>
        </div>

        <div class="resume_main">
            <div class="resume_left">
                <div class="resume_title">
                    <div style="float: left">基本信息</div>
                    <c:if test="${empty sessionScope.SESSION_RESUMEID}">
                    <div class="btn"><a href="applicant/resumeBasicInfoAdd.jsp">添加</a></div>
                    </c:if>
                    <c:if test="${not empty sessionScope.SESSION_RESUMEID}">
                    <div class="btn"><a href="ResumeBasicinfoServlet?type=updateSelect">修改</a></div>
                    </c:if>
                </div>

                <div class="all_resume">
                    <div class="table_style">
                        <table width="300" border="0" cellpadding="3" cellspacing="1" bgcolor="#EEEEEE">
                            <tr><td width="110" align="right" bgcolor="#F8F8F8" style="color: gray;">姓名：</td><td bgcolor="#F8F8F8">${basicinfo.realName}</td></tr>
                        </table>
                        <div class="he"></div>
                        <table width="300" border="0" cellpadding="3" cellspacing="1" bgcolor="#EEEEEE">
                            <tr><td width="110" align="right" bgcolor="#F8F8F8" style="color: gray;">性别：</td><td bgcolor="#F8F8F8">${basicinfo.gender}</td></tr>
                        </table>
                        <div class="he"></div>
                        <table width="300" border="0" cellpadding="3" cellspacing="1" bgcolor="#EEEEEE">
                            <tr><td width="110" align="right" bgcolor="#F8F8F8" style="color: gray;">出生日期：</td><td bgcolor="#F8F8F8">${basicinfo.birthday}</td></tr>
                        </table>
                        <div class="he"></div>
                        <table width="300" border="0" cellpadding="3" cellspacing="1" bgcolor="#EEEEEE">
                            <tr><td width="110" align="right" bgcolor="#F8F8F8" style="color: gray;">当前所在地：</td><td bgcolor="#F8F8F8">${basicinfo.currentLoc}</td></tr>
                        </table>
                        <div class="he"></div>
                        <table width="300" border="0" cellpadding="3" cellspacing="1" bgcolor="#EEEEEE">
                            <tr><td width="110" align="right" bgcolor="#F8F8F8" style="color: gray;">户口所在地：</td><td bgcolor="#F8F8F8">${basicinfo.residentLoc}</td></tr>
                        </table>
                        <div class="he"></div>
                        <table width="300" border="0" cellpadding="3" cellspacing="1" bgcolor="#EEEEEE">
                            <tr><td width="110" align="right" bgcolor="#F8F8F8" style="color: gray;">手机：</td><td bgcolor="#F8F8F8">${basicinfo.telephone}</td></tr>
                        </table>
                        <div class="he"></div>
                        <table width="300" border="0" cellpadding="3" cellspacing="1" bgcolor="#EEEEEE">
                            <tr><td width="110" align="right" bgcolor="#F8F8F8" style="color: gray;">邮件：</td><td bgcolor="#F8F8F8">${basicinfo.email}</td></tr>
                        </table>
                        <div class="he"></div>
                        <table width="300" border="0" cellpadding="3" cellspacing="1" bgcolor="#EEEEEE">
                            <tr><td width="110" align="right" bgcolor="#F8F8F8" style="color: gray;">求职意向：</td><td bgcolor="#F8F8F8">${basicinfo.jobIntension}</td></tr>
                        </table>
                        <div class="he"></div>
                        <table width="300" border="0" cellpadding="3" cellspacing="1" bgcolor="#EEEEEE">
                            <tr><td width="110" align="right" bgcolor="#F8F8F8" style="color: gray;">工作经验：</td><td bgcolor="#F8F8F8">${basicinfo.jobExperience}</td></tr>
                        </table>
                        <div class="he"></div>
                    </div>

                    <div style="float: right" class="uploade">
                        <c:choose>
                            <c:when test="${empty basicinfo.headShot}">
                                <img src="applicant/images/anonymous.png">
                            </c:when>
                            <c:otherwise>
                                <img src="applicant/images/${basicinfo.headShot}" width="140" height="140">
                            </c:otherwise>
                        </c:choose>
                        <p>&nbsp;</p>
                        <div align="center">
                            <a href="applicant/resumeBasicInfoPicUpload.jsp" class="uploade_btn">更换照片</a>
                        </div>
                    </div>
                    <div class="clear"></div>
                </div>

                <div class="resume_title"><div style="float: left">教育经历</div><div class="btn">添加</div></div>
                <div class="it-table-grid"><ul><li class="tn-border-gray tn-border-bottom it-table-grid-header"><p class="tn-name">毕业院校</p><p class="tn-date">就读时间</p><p class="tn-degree">学历</p><p class="tn-fieldofstudy">专业</p></li></ul></div>
                <div class="resume_title"><div style="float: left">项目经验</div><div class="btn">添加</div></div>
                <div class="it-table-grid"><ul><li class="tn-border-gray tn-border-bottom it-table-grid-header"><p class="tn-name">项目名称</p><p class="tn-date">参与时间</p><p class="tn-degree">担任职位</p></li></ul></div>
                <div class="resume_title"><div style="float: left">简历附件</div><div class="btn">添加</div></div>
                <div class="it-table-grid"><div class="it-table-grid">暂无附件！</div></div>
            </div>

            <iframe src="applicant/resume_right.jsp" width="297" height="440" scrolling="no" frameborder="0"></iframe>
            <div style="clear: both"></div>
        </div>
    </div>

    <jsp:include page="/foot.jsp"></jsp:include>
</body>
</html>
