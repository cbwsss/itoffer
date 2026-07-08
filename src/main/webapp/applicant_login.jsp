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
<title>&#30331;&#24405; - ITOffer</title>
<base href="<%=basePath%>">
<link href="css/base.css?v=20260708f" type="text/css" rel="stylesheet">
<link href="css/login.css?v=20260708f" type="text/css" rel="stylesheet">
<script type="text/javascript">
function validate() {
    var email = document.getElementById("email");
    var password = document.getElementById("password");
    if (email.value.trim() === "") {
        alert("\u8bf7\u8f93\u5165\u90ae\u7bb1");
        email.focus();
        return false;
    }
    if (password.value.trim() === "") {
        alert("\u8bf7\u8f93\u5165\u5bc6\u7801");
        password.focus();
        return false;
    }
    return true;
}
</script>
</head>
<body class="login-page">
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

<main class="login-shell">
  <section class="login-hero">
    <div>
      <p class="login-eyebrow">ITOffer Account</p>
      <h1>&#30331;&#24405;&#27714;&#32844;&#32773;&#20013;&#24515;</h1>
      <p>&#21516;&#27493;&#31616;&#21382;&#12289;&#26597;&#30475;&#25237;&#36882;&#35760;&#24405;&#65292;&#24182;&#33719;&#21462;&#26234;&#33021;&#32844;&#20301;&#25512;&#33616;&#12290;</p>
    </div>
    <div class="login-badges">
      <span>&#26234;&#33021;&#25512;&#33616;</span>
      <span>&#31616;&#21382;&#30452;&#36798;</span>
      <span>&#25237;&#36882;&#36319;&#36394;</span>
    </div>
  </section>

  <section class="login-panel">
    <form class="login-form-card" action="ApplicantLoginServlet" method="post" onsubmit="return validate();">
      <div class="form-head">
        <h2>&#27426;&#36814;&#22238;&#26469;</h2>
        <p>&#20351;&#29992;&#27880;&#20876;&#37038;&#31665;&#30331;&#24405;</p>
      </div>
      <label class="login-field" for="email">
        <span>&#37038;&#31665;</span>
        <input type="text" name="email" id="email" value="<%=applicantEmail%>" placeholder="name@example.com">
      </label>
      <label class="login-field" for="password">
        <span>&#23494;&#30721;</span>
        <input type="password" name="password" id="password" value="<%=applicantPwd%>" placeholder="&#36755;&#20837;&#30331;&#24405;&#23494;&#30721;">
      </label>
      <div class="login-options">
        <label><input checked="checked" name="rememberMe" id="rememberMe" type="checkbox" value="true"> &#35760;&#20303;&#23494;&#30721;</label>
        <a href="applicant_register.jsp">&#27809;&#26377;&#36134;&#21495;&#65311;&#31435;&#21363;&#27880;&#20876;</a>
      </div>
      <button type="submit" class="login-submit">&#30331;&#24405;</button>
      <input type="hidden" name="requestPath" value="${requestScope.requestPath}">
    </form>

    <aside class="login-side-card">
      <div class="login-side-visual">
        <span>IT</span>
      </div>
      <h3>&#35753;&#22909;&#32844;&#20301;&#20027;&#21160;&#38752;&#36817;&#20320;</h3>
      <p>&#23436;&#21892;&#31616;&#21382;&#21518;&#65292;&#31995;&#32479;&#20250;&#26681;&#25454;&#25216;&#33021;&#12289;&#22478;&#24066;&#21644;&#26399;&#26395;&#32844;&#20301;&#25512;&#33616;&#26356;&#21512;&#36866;&#30340;&#23703;&#20301;&#12290;</p>
      <a href="innovation.jsp">&#26597;&#30475;&#26234;&#33021;&#25307;&#32856;</a>
    </aside>
  </section>
</main>

<jsp:include page="/foot.jsp"></jsp:include>
</body>
</html>
