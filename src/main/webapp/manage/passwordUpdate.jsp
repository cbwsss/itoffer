<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
String basePath = request.getScheme() + "://" + request.getServerName() + ":"
        + request.getServerPort() + request.getContextPath() + "/";
%>
<!doctype html>
<html>
<head>
<meta charset="utf-8">
<title>密码修改</title>
<base href="<%=basePath%>">
<link href="css/manageadmin.css" rel="stylesheet" type="text/css">
<script type="text/javascript">
function checkForm() {
    var oldPwd = document.getElementById("oldPwd").value;
    var newPwd = document.getElementById("newPwd").value;
    var confirmPwd = document.getElementById("confirmPwd").value;
    if (oldPwd == "" || newPwd == "" || confirmPwd == "") {
        alert("密码不能为空");
        return false;
    }
    if (newPwd != confirmPwd) {
        alert("两次输入的新密码不一致");
        return false;
    }
    return true;
}
</script>
</head>
<body>
<div class="place"><span>位置：</span>
  <ul class="placeul"><li><a href="manage/index.html">首页</a></li><li>密码修改</li></ul>
</div>
<div class="formbody">
  <div class="usual">
    <form action="UserServlet?type=changePassword" method="post" onsubmit="return checkForm();">
      <ul class="forminfo">
        <li><label>原密码</label><input id="oldPwd" name="oldPwd" type="password" class="dfinput" style="width:360px;"></li>
        <li><label>新密码</label><input id="newPwd" name="newPwd" type="password" class="dfinput" style="width:360px;"></li>
        <li><label>确认密码</label><input id="confirmPwd" name="confirmPwd" type="password" class="dfinput" style="width:360px;"></li>
        <li><label>&nbsp;</label><input type="submit" class="btn" value="修改"></li>
        <li><label>&nbsp;</label><span style="color:#e56c0a">${requestScope.msg}</span></li>
      </ul>
    </form>
  </div>
</div>
</body>
</html>
