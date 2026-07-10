<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" errorPage="/error.jsp"%>
<%@ page import="com.qst.itoffer.bean.ResumeBasicinfo,com.qst.itoffer.dao.ResumeDAO,com.qst.itoffer.dao.ResumeExtraDAO"%>
<%
String basePath = request.getScheme() + "://" + request.getServerName() + ":"
        + request.getServerPort() + request.getContextPath() + "/";

int resumeId = 0;
Object resumeIdValue = session.getAttribute("SESSION_RESUMEID");
if (resumeIdValue instanceof Integer) {
    resumeId = (Integer) resumeIdValue;
}

ResumeBasicinfo basicinfo = new ResumeBasicinfo();
boolean hasBasicInfo = false;
boolean hasPhoto = false;
boolean hasEducation = false;
boolean hasProject = false;
boolean hasAttachment = false;
if (resumeId > 0) {
    ResumeDAO resumeDAO = new ResumeDAO();
    ResumeExtraDAO extraDAO = new ResumeExtraDAO();
    basicinfo = resumeDAO.selectBasicinfoByID(resumeId);
    hasBasicInfo = basicinfo.getBasicinfoId() != 0;
    hasPhoto = basicinfo.getHeadShot() != null && !"".equals(basicinfo.getHeadShot());
    hasEducation = !extraDAO.listEducation(resumeId).isEmpty();
    hasProject = !extraDAO.listProject(resumeId).isEmpty();
    hasAttachment = !extraDAO.listAttachment(resumeId).isEmpty();
}
int completed = (hasBasicInfo ? 1 : 0) + (hasEducation ? 1 : 0)
        + (hasProject ? 1 : 0) + (hasPhoto ? 1 : 0) + (hasAttachment ? 1 : 0);
int percent = completed * 20;
String uploadError = request.getParameter("uploadError");
String photoUrl = hasPhoto ? "applicant/images/" + basicinfo.getHeadShot() : "applicant/images/anonymous.png";
String basicInfoLink = hasBasicInfo ? "ResumeBasicinfoServlet?type=updateSelect" : "applicant/resumeBasicInfoAdd.jsp";
String resumeSectionLink = hasBasicInfo ? "ResumeBasicinfoServlet?type=select" : "applicant/resumeBasicInfoAdd.jsp";
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>更换简历照片 - ITOffer</title>
<base href="<%=basePath%>">
<link href="css/base.css?v=20260710a" type="text/css" rel="stylesheet">
<link href="css/resume.css?v=20260710a" type="text/css" rel="stylesheet">
<script>
function validatePhoto() {
  var fileInput = document.getElementById("headShot");
  if (!fileInput.files || fileInput.files.length === 0) {
    alert("请选择一张 JPG、JPEG 或 PNG 图片");
    fileInput.focus();
    return false;
  }
  var file = fileInput.files[0];
  if (!/\.(jpg|jpeg|png)$/i.test(file.name)) {
    alert("照片仅支持 JPG、JPEG 或 PNG 格式");
    fileInput.focus();
    return false;
  }
  if (file.size > 5 * 1024 * 1024) {
    alert("照片大小不能超过 5MB");
    fileInput.focus();
    return false;
  }
  return true;
}

function showPhotoPreview(input) {
  var file = input.files && input.files[0];
  var preview = document.getElementById("photoPreview");
  var fileName = document.getElementById("photoFileName");
  if (!file) {
    fileName.textContent = "尚未选择文件";
    return;
  }
  fileName.textContent = file.name;
  if (/^image\//.test(file.type)) {
    var reader = new FileReader();
    reader.onload = function (event) {
      preview.src = event.target.result;
    };
    reader.readAsDataURL(file);
  }
}
</script>
</head>
<body class="account-page resume-edit-page">
<jsp:include page="../top.jsp"></jsp:include>

<main class="account-shell">
  <section class="account-hero resume-hero">
    <div>
      <p class="eyebrow">ITOffer Resume</p>
      <h1>更换简历照片</h1>
      <p>选择一张清晰、正式的证件照，让招聘方更快建立第一印象。</p>
    </div>
    <div class="hero-actions">
      <a class="outline-btn" href="ResumeBasicinfoServlet?type=select">返回简历</a>
      <a class="primary-btn" href="ResumeBasicinfoServlet?type=preview" target="_blank">预览简历</a>
    </div>
  </section>

  <nav class="account-tabs" aria-label="个人中心导航">
    <a class="active" href="ResumeBasicinfoServlet?type=select">我的简历</a>
    <a href="JobApplyServlet?type=myapply">我的申请</a>
  </nav>

  <section class="resume-edit-layout">
    <form class="resume-form-card" action="ResumePicUploadServlet" method="post"
          enctype="multipart/form-data" onsubmit="return validatePhoto();">
      <div class="section-head">
        <div>
          <span class="section-kicker">Photo</span>
          <h2>简历照片</h2>
        </div>
        <span class="required-note">JPG / PNG · 最大 5MB</span>
      </div>

      <% if ("invalid".equals(uploadError)) { %>
      <div class="form-message error-message">照片格式不正确或文件超过 5MB，请重新选择。</div>
      <% } %>

      <div class="photo-upload-panel">
        <div class="photo-preview-card">
          <img id="photoPreview" src="<%=photoUrl%>" alt="当前简历照片">
          <span>当前照片</span>
        </div>
        <label class="photo-dropzone" for="headShot">
          <span class="upload-icon" aria-hidden="true">↑</span>
          <strong>选择新的照片</strong>
          <span>建议使用正面、清晰、光线自然的证件照</span>
          <span id="photoFileName" class="photo-file-name">尚未选择文件</span>
          <input name="headShot" id="headShot" type="file" accept="image/jpeg,image/png"
                 onchange="showPhotoPreview(this)">
        </label>
      </div>

      <div class="form-actions">
        <button type="submit" class="primary-btn">保存照片</button>
        <button type="button" class="outline-btn" onclick="window.location.href='ResumeBasicinfoServlet?type=select';">取消</button>
      </div>
    </form>

    <aside class="account-side">
      <div class="side-card resume-progress-card">
        <div class="side-card-heading">
          <h2>简历完成度</h2>
          <strong><%=percent%>%</strong>
        </div>
        <div class="progress-track"><span style="width: <%=percent%>%"></span></div>
        <p>照片上传后，简历完整度会自动更新。</p>
      </div>
      <div class="side-card resume-nav-card">
        <h2>简历编辑</h2>
        <a href="<%=basicInfoLink%>"><span>基本信息</span><em class="<%=hasBasicInfo ? "done" : "pending"%>"><%=hasBasicInfo ? "已完成" : "待完善"%></em></a>
        <a href="<%=resumeSectionLink%>#education"><span>教育经历</span><em class="<%=hasEducation ? "done" : "pending"%>"><%=hasEducation ? "已完成" : "待完善"%></em></a>
        <a href="<%=resumeSectionLink%>#project"><span>项目经验</span><em class="<%=hasProject ? "done" : "pending"%>"><%=hasProject ? "已完成" : "待完善"%></em></a>
        <a class="current" href="applicant/resumeBasicInfoPicUpload.jsp"><span>简历照片</span><em class="<%=hasPhoto ? "done" : "pending"%>"><%=hasPhoto ? "已完成" : "待完善"%></em></a>
        <a href="<%=hasBasicInfo ? "applicant/resumeAttachmentAdd.jsp" : "applicant/resumeBasicInfoAdd.jsp"%>"><span>简历附件</span><em class="<%=hasAttachment ? "done" : "pending"%>"><%=hasAttachment ? "已完成" : "待完善"%></em></a>
      </div>
      <div class="side-card">
        <h2>求职工具</h2>
        <a href="innovation.jsp">智能岗位推荐</a>
        <a href="JobApplyServlet?type=myapply">我的申请</a>
      </div>
    </aside>
  </section>
</main>

<jsp:include page="/foot.jsp"></jsp:include>
</body>
</html>
