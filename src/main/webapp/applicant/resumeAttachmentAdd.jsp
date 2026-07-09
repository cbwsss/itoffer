<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
String basePath = request.getScheme() + "://" + request.getServerName() + ":"
        + request.getServerPort() + request.getContextPath() + "/";
%>
<!doctype html>
<html>
<head>
<meta charset="utf-8">
<title>添加简历附件 - ITOffer</title>
<base href="<%=basePath%>">
<link href="css/base.css?v=20260708h" type="text/css" rel="stylesheet">
<link href="css/resume.css?v=20260708h" type="text/css" rel="stylesheet">
<script>
function validateAttachment() {
  var fileInput = document.getElementById("resumeFile");
  if (fileInput.files.length == 0) {
    alert("请选择要上传的附件");
    fileInput.focus();
    return false;
  }
  var file = fileInput.files[0];
  var allowed = /\.(pdf|doc|docx|jpg|jpeg|png)$/i;
  if (!allowed.test(file.name)) {
    alert("附件仅支持 PDF、Word 或图片文件");
    fileInput.focus();
    return false;
  }
  if (file.size > 5 * 1024 * 1024) {
    alert("附件大小不能超过 5MB");
    fileInput.focus();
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
      <h1>添加简历附件</h1>
      <p>上传 PDF、Word、作品集截图等材料，让企业能查看更完整的经历证明。</p>
    </div>
    <div class="hero-actions">
      <a class="outline-btn" href="ResumeBasicinfoServlet?type=select">返回简历</a>
    </div>
  </section>

  <section class="resume-edit-layout">
    <form class="resume-form-card" action="ResumeExtraServlet?type=addAttachment" method="post" enctype="multipart/form-data" onsubmit="return validateAttachment();">
      <div class="section-head">
        <div>
          <span class="section-kicker">Attachment</span>
          <h2>简历附件</h2>
        </div>
        <span class="required-note">最大 5MB</span>
      </div>

      <label class="upload-dropzone" for="resumeFile">
        <strong>选择附件文件</strong>
        <span>支持 PDF、DOC、DOCX、JPG、PNG</span>
        <input id="resumeFile" name="resumeFile" type="file" accept=".pdf,.doc,.docx,.jpg,.jpeg,.png">
      </label>

      <div class="form-actions">
        <button type="submit" class="primary-btn">上传</button>
        <button type="button" class="outline-btn" onclick="window.location.href='ResumeBasicinfoServlet?type=select';">返回</button>
      </div>
    </form>

    <aside class="account-side">
      <div class="side-card">
        <h2>上传建议</h2>
        <p>优先上传 PDF 简历或作品集，文件名建议包含姓名和岗位方向。</p>
      </div>
    </aside>
  </section>
</main>

<jsp:include page="/foot.jsp"></jsp:include>
</body>
</html>
