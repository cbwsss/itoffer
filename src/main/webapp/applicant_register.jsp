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
<title>注册 - ITOffer</title>
<base href="<%=basePath%>">
<link href="css/base.css" type="text/css" rel="stylesheet" />
<link href="css/register.css" type="text/css" rel="stylesheet" />
<script type="text/javascript">
    var xhr = false;
    function createXHR() {
        try {
            xhr = new XMLHttpRequest();
        } catch (e) {
            try {
                xhr = new ActiveXObject("Microsoft.XMLHTTP");
            } catch (e1) {
                xhr = false;
            }
        }
        if (!xhr) {
            alert("初始化XMLHttpRequest对象失败！");
        }
    }

    function ajaxValidate(emailObj) {
        createXHR();
        var url = "ApplicantRegisterServlet";
        var content = "type=emailAjaxValidate&email=" + encodeURIComponent(emailObj.value);
        xhr.open("POST", url, true);
        xhr.onreadystatechange = function() {
            if (xhr.readyState == 4 && xhr.status == 200) {
                document.getElementById("emailValidate").innerHTML = xhr.responseText;
            }
        };
        xhr.setRequestHeader("CONTENT-TYPE", "application/x-www-form-urlencoded");
        xhr.send(content);
    }

    function validate() {
        var email = document.getElementById("email");
        var password = document.getElementById("password");
        var agree = document.getElementById("agree");
        var pattern = /^([a-zA-Z0-9_-])+@([a-zA-Z0-9_-])+(.[a-zA-Z0-9_-])+/;

        if (email.value == "") {
            alert("邮箱不能为空！");
            email.focus();
            return false;
        } else if (!pattern.test(email.value)) {
            alert("请输入正确的邮箱格式！");
            email.focus();
            return false;
        }
        if (password.value == "") {
            alert("密码不能为空！");
            password.focus();
            return false;
        } else if (password.value.length < 6 || password.value.length > 12) {
            alert("密码长度不符合要求，请输入6-12位密码！");
            password.focus();
            return false;
        }
        if (!agree.checked) {
            alert("请先同意本站服务条款！");
            return false;
        }
        return true;
    }

    function showdiv() {
        document.getElementById("bg").style.display = "block";
        document.getElementById("show").style.display = "block";
    }

    function hidediv() {
        document.getElementById("bg").style.display = "none";
        document.getElementById("show").style.display = "none";
    }
</script>
</head>
<body>
    <jsp:include page="top.jsp"></jsp:include>

    <div class="content">
        <div class="page_name">注册</div>
        <div class="login_content">
            <form action="ApplicantRegisterServlet" method="post" onsubmit="return validate();">
                <div class="login_l">
                    <div class="span1">
                        <label class="tn-form-label">邮箱：</label>
                        <input class="tn-textbox" type="text" name="email" id="email" onblur="ajaxValidate(this)">
                        <label style="color: red" id="emailValidate"></label>
                    </div>
                    <div class="span1">
                        <label class="tn-form-label">密码：</label>
                        <input class="tn-textbox" type="password" name="password" id="password">
                    </div>
                    <div class="tn-form-row-button">
                        <div class="span1">
                            <input name="submit" type="submit" class="tn-button-text" value="立即注册">
                            <p class="it-register-text">
                                <input name="agree" id="agree" class="tn-checkbox" checked="checked" type="checkbox">
                                <label>同意本站服务条款</label>
                                <a href="javascript:showdiv();">查看</a>
                            </p>
                        </div>
                    </div>
                    <div class="clear"></div>
                </div>
            </form>
            <div class="register_r">
                <p align="center">
                    <br><br><b>已有帐号？</b><a href="applicant_login.jsp">登录</a>
                </p>
                <div>
                    <img height="230" src="images/reg_pic.jpg">
                </div>
            </div>
        </div>
    </div>

    <div id="bg"></div>
    <div id="show">
        <center>
            服务条款<br />欢迎加入ITOffer。
        </center>
        免责声明：<br />
        用户在本站登记的简历信息，必须完整、正确。本站有权在不经用户允许的情况下删除违反相关规定的信息。
        <br />
        用户必须同意使用本站仅用于合法目的。
        <center>
            <input type="button" onclick="javascript:hidediv()" class="tn-button-text" value="我明白了">
        </center>
    </div>

    <jsp:include page="/foot.jsp"></jsp:include>
</body>
</html>
