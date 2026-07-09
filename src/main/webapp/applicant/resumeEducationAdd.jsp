<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
String basePath = request.getScheme() + "://" + request.getServerName() + ":"
        + request.getServerPort() + request.getContextPath() + "/";
%>
<!doctype html>
<html>
<head>
<meta charset="utf-8">
<title>添加教育经历 - ITOffer</title>
<base href="<%=basePath%>">
<link href="css/base.css?v=20260708h" type="text/css" rel="stylesheet">
<link href="css/resume.css?v=20260708h" type="text/css" rel="stylesheet">
<script>
function validateEducation() {
  var school = document.getElementById("school");
  var studyTime = document.getElementById("studyTime");
  var degree = document.getElementById("degree");
  var major = document.getElementById("major");
  if (school.value.trim() == "") {
    alert("请填写毕业院校");
    school.focus();
    return false;
  }
  if (studyTime.value.trim() == "") {
    alert("请填写就读时间，例如：2022/09-2026/06");
    studyTime.focus();
    return false;
  }
  if (degree.value == "") {
    alert("请选择学历");
    degree.focus();
    return false;
  }
  if (major.value.trim() == "") {
    alert("请填写专业");
    major.focus();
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
      <h1>添加教育经历</h1>
      <p>填写学校、时间、学历和专业，便于企业快速判断教育背景。</p>
    </div>
    <div class="hero-actions">
      <a class="outline-btn" href="ResumeBasicinfoServlet?type=select">返回简历</a>
    </div>
  </section>

  <section class="resume-edit-layout">
    <form class="resume-form-card" action="ResumeExtraServlet?type=addEducation" method="post" onsubmit="return validateEducation();">
      <div class="section-head">
        <div>
          <span class="section-kicker">Education</span>
          <h2>教育经历</h2>
        </div>
        <span class="required-note">* 为必填项</span>
      </div>

      <div class="form-grid">
        <label class="form-field required">
          <span>毕业院校</span>
          <input id="school" name="school" type="text" maxlength="100" placeholder="例如：山东大学">
        </label>
        <label class="form-field required">
          <span>就读时间</span>
          <input id="studyTime" name="studyTime" type="text" maxlength="100" placeholder="例如：2022/09-2026/06">
        </label>
        <label class="form-field required">
          <span>学历</span>
          <select id="degree" name="degree">
            <option value="">请选择学历</option>
            <option value="大专">大专</option>
            <option value="本科">本科</option>
            <option value="硕士">硕士</option>
            <option value="博士">博士</option>
          </select>
        </label>
        <label class="form-field required">
          <span>专业</span>
          <input id="major" name="major" type="text" maxlength="100" placeholder="例如：软件工程">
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
        <p>时间格式保持统一，学历选择标准项，专业尽量写完整名称。</p>
      </div>
    </aside>
  </section>
</main>

<jsp:include page="/foot.jsp"></jsp:include>
</body>
</html>
