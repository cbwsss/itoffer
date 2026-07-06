<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme() + "://"
        + request.getServerName() + ":" + request.getServerPort()
        + path + "/";
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>登录 - ITOffer</title>
<base href="<%=basePath%>">
<link href="css/base.css" type="text/css" rel="stylesheet"/>
<link href="css/login.css" type="text/css" rel="stylesheet"/>
<script type="text/javascript">
    function validate() {
        var email = document.getElementById("email");
        var password = document.getElementById("password");
        if (email.value == "") {
            alert("邮箱不能为空！");
            email.focus();
            return false;
        }
        if (password.value == "") {
            alert("密码不能为空！");
            password.focus();
            return false;
        }
        return true;
    }
</script>
</head>
<body>
<%
String applicantEmail = "";
String applicantPwd = "";
Cookie[] cookies = request.getCookies();
if (cookies != null) {
    for (Cookie cookie : cookies) {
        if ("COOKIE_APPLICANTEMAIL".equals(cookie.getName())) {
            applicantEmail = com.qst.itoffer.util.CookieEncryptTool.decodeBase64(cookie.getValue());
        }
        if ("COOKIE_APPLICANTPWD".equals(cookie.getName())) {
            applicantPwd = com.qst.itoffer.util.CookieEncryptTool.decodeBase64(cookie.getValue());
        }
    }
}
%>
    <jsp:include page="top.jsp"></jsp:include>

    <div class="content">
        <div class="page_name">登录</div>
        <div class="login_content">
            <form action="ApplicantLoginServlet" method="post" onsubmit="return validate();">
                <div class="login_l">
                    <p class="font14" style="color: gray">使用注册邮箱登录</p>
                    <div class="span1">
                        <label class="tn-form-label">邮箱：</label>
                        <input class="tn-textbox" type="text" name="email" id="email" value="<%=applicantEmail%>">
                    </div>
                    <div class="span1">
                        <label class="tn-form-label">密码：</label>
                        <input class="tn-textbox" type="password" name="password" id="password" value="<%=applicantPwd%>">
                    </div>
                    <div class="tn-form-row-button">
                        <div class="span1">
                            <input name="submit" type="submit" class="tn-button-text" value="登  录">
                            <span class="it-register-text">
                                <input checked="checked" name="rememberMe" id="rememberMe"
                                       class="tn-checkbox" type="checkbox" value="true">
                                <label for="rememberMe" style="color: gray">记住密码</label>
                            </span>
                        </div>
                    </div>
                    <div class="clear"></div>
                    <input type="hidden" name="requestPath" value="${requestScope.requestPath}">
                </div>
            </form>
            <div class="login_r">
                <p align="center">
                    <b>还没有帐号？</b><a href="applicant_register.jsp">10秒钟快速注册</a>
                </p>
                <div>
                    <img src="images/login_pic.jpg">
                </div>
                <div class="clear"></div>
            </div>
            <div class="clear"></div>
        </div>
    </div>

    <jsp:include page="/foot.jsp"></jsp:include>
</body>
</html>
