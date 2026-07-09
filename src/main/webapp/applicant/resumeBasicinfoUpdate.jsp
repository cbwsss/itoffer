<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme() + "://" + request.getServerName() + ":"
        + request.getServerPort() + path + "/";
%>
<!DOCTYPE html>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>修改简历基本信息 - ITOffer</title>
<base href="<%=basePath%>">
<link href="css/base.css?v=20260708g" type="text/css" rel="stylesheet">
<link href="css/resume.css?v=20260708g" type="text/css" rel="stylesheet">
<script src="js/Calendar6.js" type="text/javascript" language="javascript"></script>
<script type="text/javascript">
function validate() {
  var realname = document.getElementById("realName");
  var telephone = document.getElementById("telephone");
  var email = document.getElementById("email");
  var birthdayInput = document.getElementById("birthday");
  var jobIntension = document.getElementById("jobIntension");
  var emailPattern = /^([a-zA-Z0-9_-])+@([a-zA-Z0-9_-])+(\.[a-zA-Z0-9_-])+/;
  var phonePattern = /^1[3-9]\d{9}$/;

  if (realname.value == "") {
    alert("姓名不能为空");
    realname.focus();
    return false;
  }
  if (telephone.value == "") {
    alert("手机不能为空");
    telephone.focus();
    return false;
  } else if (!phonePattern.test(telephone.value)) {
    alert("请输入11位中国大陆手机号，例如：13812345678");
    telephone.focus();
    return false;
  }
  if (email.value == "") {
    alert("邮箱不能为空");
    email.focus();
    return false;
  } else if (!emailPattern.test(email.value)) {
    alert("邮箱格式不正确");
    email.focus();
    return false;
  }
  if (jobIntension.value == "") {
    alert("请选择求职意向，便于系统按职位分类推荐岗位");
    jobIntension.focus();
    return false;
  }
  if (birthdayInput.value != "") {
    var dateRegex = /^(\d{4})-(\d{2})-(\d{2})$/;
    var matchResult = birthdayInput.value.match(dateRegex);
    if (!matchResult) {
      alert("日期格式不正确，请使用yyyy-MM-dd格式");
      birthdayInput.focus();
      return false;
    }
    var year = parseInt(matchResult[1], 10);
    var month = parseInt(matchResult[2], 10);
    var day = parseInt(matchResult[3], 10);
    var testDate = new Date(year, month - 1, day);
    if (testDate.getFullYear() != year || testDate.getMonth() + 1 != month || testDate.getDate() != day) {
      alert("日期不合法，请输入有效的年月日");
      birthdayInput.focus();
      return false;
    }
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
      <h1>修改基本信息</h1>
      <p>保持联系方式、求职意向和工作经验准确，方便企业快速评估并联系你。</p>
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
    <form class="resume-form-card" action="ResumeBasicinfoServlet?type=update" method="post" onsubmit="return validate();">
      <input type="hidden" name="basicinfoId" value="${basicinfo.basicinfoId}">
      <div class="section-head">
        <div>
          <span class="section-kicker">Profile</span>
          <h2>基本信息</h2>
        </div>
        <span class="required-note">* 为必填项</span>
      </div>

      <div class="form-grid">
        <label class="form-field required">
          <span>姓名</span>
          <input type="text" id="realName" name="realName" value="${basicinfo.realName}" placeholder="请输入真实姓名">
        </label>
        <div class="form-field">
          <span>性别</span>
          <div class="segmented-radio">
            <label><input type="radio" name="gender" value="男" <c:if test="${basicinfo.gender=='男'}">checked="checked"</c:if>>男</label>
            <label><input type="radio" name="gender" value="女" <c:if test="${basicinfo.gender=='女'}">checked="checked"</c:if>>女</label>
          </div>
        </div>
        <label class="form-field">
          <span>出生日期</span>
          <input name="birthday" type="text" id="birthday" onclick="SelectDate(this)" readonly="readonly" value='<fmt:formatDate value="${basicinfo.birthday}" pattern="yyyy-MM-dd"/>' placeholder="yyyy-MM-dd">
        </label>
        <label class="form-field">
          <span>当前所在地</span>
          <input type="text" name="currentLoc" value="${basicinfo.currentLoc}" placeholder="例如：上海">
        </label>
        <label class="form-field">
          <span>户口所在地</span>
          <input type="text" name="residentLoc" value="${basicinfo.residentLoc}" placeholder="例如：江苏">
        </label>
        <label class="form-field required">
          <span>手机</span>
          <input type="tel" id="telephone" name="telephone" value="${basicinfo.telephone}" maxlength="11" placeholder="请输入11位手机号">
        </label>
        <label class="form-field required">
          <span>邮箱</span>
          <input type="text" id="email" name="email" value="${basicinfo.email}" placeholder="name@example.com">
        </label>
        <label class="form-field required">
          <span>求职意向</span>
          <select id="jobIntension" name="jobIntension">
            <option value="">请选择最接近的岗位方向</option>
            <option value="Java开发工程师" <c:if test="${basicinfo.jobIntension=='Java开发工程师' || basicinfo.jobIntension=='java' || basicinfo.jobIntension=='Java'}">selected="selected"</c:if>>Java开发工程师</option>
            <option value="前端开发工程师" <c:if test="${basicinfo.jobIntension=='前端开发工程师'}">selected="selected"</c:if>>前端开发工程师</option>
            <option value="后端开发工程师" <c:if test="${basicinfo.jobIntension=='后端开发工程师'}">selected="selected"</c:if>>后端开发工程师</option>
            <option value="软件测试工程师" <c:if test="${basicinfo.jobIntension=='软件测试工程师'}">selected="selected"</c:if>>软件测试工程师</option>
            <option value="数据分析师" <c:if test="${basicinfo.jobIntension=='数据分析师'}">selected="selected"</c:if>>数据分析师</option>
            <option value="AI数据标注" <c:if test="${basicinfo.jobIntension=='AI数据标注'}">selected="selected"</c:if>>AI数据标注</option>
            <option value="产品运营专员" <c:if test="${basicinfo.jobIntension=='产品运营专员'}">selected="selected"</c:if>>产品运营专员</option>
            <option value="UI设计师" <c:if test="${basicinfo.jobIntension=='UI设计师'}">selected="selected"</c:if>>UI设计师</option>
            <option value="技术支持工程师" <c:if test="${basicinfo.jobIntension=='技术支持工程师'}">selected="selected"</c:if>>技术支持工程师</option>
            <option value="信息技术教师" <c:if test="${basicinfo.jobIntension=='信息技术教师'}">selected="selected"</c:if>>信息技术教师</option>
            <option value="银行科技管培生" <c:if test="${basicinfo.jobIntension=='银行科技管培生'}">selected="selected"</c:if>>银行科技管培生</option>
            <option value="自动化实施工程师" <c:if test="${basicinfo.jobIntension=='自动化实施工程师'}">selected="selected"</c:if>>自动化实施工程师</option>
          </select>
          <small class="field-hint">使用标准岗位方向，智能推荐和职位分类匹配会更准确。</small>
        </label>
        <label class="form-field">
          <span>工作经验</span>
          <select name="jobExperience">
            <option value="0">请选择</option>
            <option value="刚刚参加工作" <c:if test="${basicinfo.jobExperience=='刚刚参加工作'}">selected="selected"</c:if>>刚刚参加工作</option>
            <option value="已工作一年" <c:if test="${basicinfo.jobExperience=='已工作一年'}">selected="selected"</c:if>>已工作一年</option>
            <option value="已工作二年" <c:if test="${basicinfo.jobExperience=='已工作二年'}">selected="selected"</c:if>>已工作二年</option>
            <option value="已工作三年" <c:if test="${basicinfo.jobExperience=='已工作三年'}">selected="selected"</c:if>>已工作三年</option>
            <option value="已工作三年以上" <c:if test="${basicinfo.jobExperience=='已工作三年以上'}">selected="selected"</c:if>>已工作三年以上</option>
          </select>
        </label>
      </div>

      <div class="form-actions">
        <button type="submit" class="primary-btn">保存</button>
        <button type="button" class="outline-btn" onclick="window.location.href='ResumeBasicinfoServlet?type=select';">返回</button>
      </div>
    </form>

    <aside class="account-side">
      <div class="side-card">
        <h2>编辑建议</h2>
        <p>填写真实姓名和可联系手机号，求职意向尽量使用明确岗位名称，便于智能招聘推荐。</p>
      </div>
      <div class="side-card">
        <h2>下一步</h2>
        <a href="applicant/resumeEducationAdd.jsp">添加教育经历</a>
        <a href="applicant/resumeProjectAdd.jsp">添加项目经验</a>
        <a href="applicant/resumeAttachmentAdd.jsp">上传简历附件</a>
      </div>
    </aside>
  </section>
</main>

<jsp:include page="/foot.jsp"></jsp:include>
</body>
</html>
