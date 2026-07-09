<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
String basePath = request.getScheme() + "://" + request.getServerName() + ":"
        + request.getServerPort() + request.getContextPath() + "/";
%>
<!doctype html>
<html>
<head>
<meta charset="utf-8">
<title>添加项目经验 - ITOffer</title>
<base href="<%=basePath%>">
<link href="css/base.css?v=20260708h" type="text/css" rel="stylesheet">
<link href="css/resume.css?v=20260708h" type="text/css" rel="stylesheet">
<script>
function validateProject() {
  var projectName = document.getElementById("projectName");
  var projectTime = document.getElementById("projectTime");
  var position = document.getElementById("position");
  if (projectName.value.trim() == "") {
    alert("请填写项目名称");
    projectName.focus();
    return false;
  }
  if (projectTime.value.trim() == "") {
    alert("请填写参与时间，例如：2025/03-2025/06");
    projectTime.focus();
    return false;
  }
  if (position.value.trim() == "") {
    alert("请填写担任职位或负责内容");
    position.focus();
    return false;
  }
  return true;
}
</script>
</head>
<body class="account-page resume-edit-page">
<jsp:include page="../top.jsp"></jsp:include>

<main class="account-shell">
  <section class="account-hero resume-hero">
    <div>
      <p class="eyebrow">ITOffer Resume</p>
      <h1>添加项目经验</h1>
      <p>记录项目名称、参与时间和职责，帮助岗位推荐识别你的实践方向。</p>
    </div>
    <div class="hero-actions">
      <a class="outline-btn" href="ResumeBasicinfoServlet?type=select">返回简历</a>
    </div>
  </section>

  <section class="resume-edit-layout">
    <form class="resume-form-card" action="ResumeExtraServlet?type=addProject" method="post" onsubmit="return validateProject();">
      <div class="section-head">
        <div>
          <span class="section-kicker">Project</span>
          <h2>项目经验</h2>
        </div>
        <span class="required-note">* 为必填项</span>
      </div>

      <div class="form-grid">
        <label class="form-field required">
          <span>项目名称</span>
          <input id="projectName" name="projectName" type="text" maxlength="100" placeholder="例如：校园招聘管理系统">
        </label>
        <label class="form-field required">
          <span>参与时间</span>
          <input id="projectTime" name="projectTime" type="text" maxlength="100" placeholder="例如：2025/03-2025/06">
        </label>
        <label class="form-field required wide-field">
          <span>担任职位</span>
          <input id="position" name="position" type="text" maxlength="100" placeholder="例如：后端开发，负责简历模块和职位匹配">
        </label>
      </div>

      <div class="form-actions">
        <button type="submit" class="primary-btn">保存</button>
        <button type="button" class="outline-btn" onclick="window.location.href='ResumeBasicinfoServlet?type=select';">返回</button>
      </div>
    </form>

    <aside class="account-side">
      <div class="side-card">
        <h2>填写建议</h2>
        <p>职责里写清技术栈、模块和结果，比只写“参与开发”更利于岗位匹配。</p>
      </div>
    </aside>
  </section>
</main>

<jsp:include page="/foot.jsp"></jsp:include>
</body>
</html>
