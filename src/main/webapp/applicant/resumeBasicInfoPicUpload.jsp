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
<title>简历基本信息 - ITOffer</title>
<base href="<%=basePath%>">
<link href="css/base.css" type="text/css" rel="stylesheet"/>
<link href="css/resume.css" type="text/css" rel="stylesheet"/>
<script type="text/javascript">
    function validate() {
        var headShot = document.getElementById("headShot");
        if (headShot.value == "") {
            alert("请选择要上传的头像！");
            headShot.focus();
            return false;
        }
        return true;
    }
</script>
</head>
<body>
    <jsp:include page="../top.jsp"></jsp:include>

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
                    <div style="float: left">简历照片</div>
                </div>
                <div class="all_resume">
                    <form action="ResumePicUploadServlet" method="post"
                          enctype="multipart/form-data" onsubmit="return validate();">
                        <div class="table_style" style="margin-left: 150px;">
                            <div class="uploade">
                                <div align="center">
                                    <img src="applicant/images/anonymous.png" width="150" height="150">
                                    <p>&nbsp;</p>
                                    <input name="headShot" id="headShot" type="file" value="上传照片">
                                </div>
                            </div>
                            <div class="clear"></div>
                            <div class="he"></div>
                            <div align="center">
                                <input name="submit" type="submit" class="save1" value="保存">
                                <input name="reset" type="reset" class="cancel2" value="取消">
                            </div>
                        </div>
                    </form>
                </div>
            </div>
            <iframe src="applicant/resume_right.jsp" width="297" height="440" scrolling="no" frameborder="0"></iframe>
            <div style="clear: both"></div>
        </div>
    </div>
    <jsp:include page="/foot.jsp"></jsp:include>
</body>
</html>
