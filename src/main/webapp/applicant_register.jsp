<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme() + "://"
        + request.getServerName() + ":" + request.getServerPort()
        + path + "/";
%>
<!DOCTYPE html>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>&#27880;&#20876; - ITOffer</title>
<base href="<%=basePath%>">
<link href="css/base.css?v=20260708f" type="text/css" rel="stylesheet">
<link href="css/login.css?v=20260708f" type="text/css" rel="stylesheet">
<link href="css/register.css?v=20260708f" type="text/css" rel="stylesheet">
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
}
function ajaxValidate(emailObj) {
    createXHR();
    if (!xhr || emailObj.value.trim() === "") {
        return;
    }
    xhr.open("POST", "ApplicantRegisterServlet", true);
    xhr.onreadystatechange = function() {
        if (xhr.readyState == 4 && xhr.status == 200) {
            document.getElementById("emailValidate").innerHTML = xhr.responseText;
        }
    };
    xhr.setRequestHeader("CONTENT-TYPE", "application/x-www-form-urlencoded");
    xhr.send("type=emailAjaxValidate&email=" + encodeURIComponent(emailObj.value));
}
function validate() {
    var email = document.getElementById("email");
    var password = document.getElementById("password");
    var agree = document.getElementById("agree");
    var pattern = /^([a-zA-Z0-9_-])+@([a-zA-Z0-9_-])+(.[a-zA-Z0-9_-])+/;
    if (email.value.trim() === "") {
        alert("\u8bf7\u8f93\u5165\u90ae\u7bb1");
        email.focus();
        return false;
    }
    if (!pattern.test(email.value)) {
        alert("\u8bf7\u8f93\u5165\u6b63\u786e\u7684\u90ae\u7bb1\u683c\u5f0f");
        email.focus();
        return false;
    }
    if (password.value.trim() === "") {
        alert("\u8bf7\u8f93\u5165\u5bc6\u7801");
        password.focus();
        return false;
    }
    if (password.value.length < 6 || password.value.length > 12) {
        alert("\u5bc6\u7801\u957f\u5ea6\u9700\u89816-12\u4f4d");
        password.focus();
        return false;
    }
    if (!agree.checked) {
        alert("\u8bf7\u5148\u540c\u610f\u670d\u52a1\u6761\u6b3e");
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
<body class="login-page">
<jsp:include page="top.jsp"></jsp:include>

<main class="login-shell register-shell">
  <section class="login-hero">
    <div>
      <p class="login-eyebrow">Join ITOffer</p>
      <h1>&#21019;&#24314;&#27714;&#32844;&#32773;&#36134;&#21495;</h1>
      <p>&#24314;&#31435;&#31616;&#21382;&#12289;&#31649;&#29702;&#25237;&#36882;&#65292;&#24182;&#33719;&#21462;&#19982;&#20320;&#25216;&#33021;&#21305;&#37197;&#30340;&#32844;&#20301;&#25512;&#33616;&#12290;</p>
    </div>
    <div class="login-badges">
      <span>&#24555;&#36895;&#27880;&#20876;</span>
      <span>&#23433;&#20840;&#30331;&#24405;</span>
      <span>&#26234;&#33021;&#21305;&#37197;</span>
    </div>
  </section>

  <section class="login-panel">
    <form class="login-form-card" action="ApplicantRegisterServlet" method="post" onsubmit="return validate();">
      <div class="form-head">
        <h2>&#31435;&#21363;&#27880;&#20876;</h2>
        <p>&#20351;&#29992;&#37038;&#31665;&#24320;&#21551;&#20320;&#30340;&#27714;&#32844;&#26053;&#31243;</p>
      </div>
      <label class="login-field" for="email">
        <span>&#37038;&#31665;</span>
        <input type="text" name="email" id="email" onblur="ajaxValidate(this)" placeholder="name@example.com">
      </label>
      <div class="field-tip" id="emailValidate"></div>
      <label class="login-field" for="password">
        <span>&#23494;&#30721;</span>
        <input type="password" name="password" id="password" placeholder="6-12&#20301;&#23494;&#30721;">
      </label>
      <div class="login-options">
        <label><input name="agree" id="agree" checked="checked" type="checkbox"> &#21516;&#24847;&#26412;&#31449;&#26381;&#21153;&#26465;&#27454;</label>
        <a href="javascript:showdiv();">&#26597;&#30475;&#26465;&#27454;</a>
      </div>
      <button type="submit" class="login-submit">&#31435;&#21363;&#27880;&#20876;</button>
    </form>

    <aside class="login-side-card">
      <div class="login-side-visual"><span>GO</span></div>
      <h3>&#24050;&#26377;&#36134;&#21495;&#65311;</h3>
      <p>&#30331;&#24405;&#21518;&#21487;&#20197;&#30452;&#25509;&#23436;&#21892;&#31616;&#21382;&#12289;&#26597;&#30475;&#25237;&#36882;&#35760;&#24405;&#21644;&#32844;&#20301;&#25512;&#33616;&#12290;</p>
      <a href="applicant_login.jsp">&#21435;&#30331;&#24405;</a>
    </aside>
  </section>
</main>

<div id="bg"></div>
<div id="show" class="terms-modal">
  <h3>&#26381;&#21153;&#26465;&#27454;</h3>
  <p>&#27426;&#36814;&#20351;&#29992; ITOffer&#12290;&#35831;&#20445;&#35777;&#31616;&#21382;&#20449;&#24687;&#30495;&#23454;&#12289;&#20934;&#30830;&#12289;&#23436;&#25972;&#12290;</p>
  <p>&#24179;&#21488;&#20165;&#29992;&#20110;&#21512;&#27861;&#25307;&#32856;&#19982;&#27714;&#32844;&#30446;&#30340;&#65292;&#23545;&#36829;&#35268;&#20449;&#24687;&#20445;&#30041;&#22788;&#29702;&#26435;&#21033;&#12290;</p>
  <button type="button" onclick="hidediv()" class="login-submit">&#25105;&#30693;&#36947;&#20102;</button>
</div>

<jsp:include page="/foot.jsp"></jsp:include>
</body>
</html>
