<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme() + "://" + request.getServerName() + ":"
        + request.getServerPort() + path + "/";
%>
<!DOCTYPE html>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>填写简历基本信息 - ITOffer</title>
<base href="<%=basePath%>">
<link href="css/base.css?v=20260708g" type="text/css" rel="stylesheet">
<link href="css/resume.css?v=20260708g" type="text/css" rel="stylesheet">
<script src="js/Calendar6.js" type="text/javascript" language="javascript"></script>
<script type="text/javascript">
function validate() {
  var realname = document.getElementById("realname");
  var telephone = document.getElementById("telephone");
  var email = document.getElementById("email");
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
      <h1>填写基本信息</h1>
      <p>先完成基础资料，再补充教育经历、项目经验和附件，系统会据此推荐岗位。</p>
    </div>
    <div class="hero-actions">
      <a class="outline-btn" href="ResumeBasicinfoServlet?type=select">返回简历</a>
      <a class="primary-btn" href="innovation.jsp">智能推荐</a>
    </div>
  </section>

  <nav class="account-tabs" aria-label="个人中心导航">
    <a class="active" href="ResumeBasicinfoServlet?type=select">我的简历</a>
    <a href="JobApplyServlet?type=myapply">我的申请</a>
  </nav>

  <section class="resume-edit-layout">
    <form class="resume-form-card" action="ResumeBasicinfoServlet?type=add" method="post" onsubmit="return validate();">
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
          <input type="text" id="realname" name="realName" placeholder="请输入真实姓名">
        </label>
        <div class="form-field">
          <span>性别</span>
          <div class="segmented-radio">
            <label><input type="radio" name="gender" checked="checked" value="男">男</label>
            <label><input type="radio" name="gender" value="女">女</label>
          </div>
        </div>
        <label class="form-field">
          <span>出生日期</span>
          <input name="birthday" type="text" id="birthday" onclick="SelectDate(this)" readonly="readonly" placeholder="yyyy-MM-dd">
        </label>
        <label class="form-field">
          <span>当前所在地</span>
          <input type="text" name="currentLoc" placeholder="例如：上海">
        </label>
        <label class="form-field">
          <span>户口所在地</span>
          <input type="text" name="residentLoc" placeholder="例如：江苏">
        </label>
        <label class="form-field required">
          <span>手机</span>
          <input type="tel" id="telephone" name="telephone" maxlength="11" placeholder="请输入11位手机号">
        </label>
        <label class="form-field required">
          <span>邮箱</span>
          <input type="text" id="email" name="email" placeholder="name@example.com">
        </label>
        <label class="form-field required">
          <span>求职意向</span>
          <select id="jobIntension" name="jobIntension">
            <option value="">请选择最接近的岗位方向</option>
            <option value="Java开发工程师">Java开发工程师</option>
            <option value="前端开发工程师">前端开发工程师</option>
            <option value="后端开发工程师">后端开发工程师</option>
            <option value="软件测试工程师">软件测试工程师</option>
            <option value="数据分析师">数据分析师</option>
            <option value="AI数据标注">AI数据标注</option>
            <option value="产品运营专员">产品运营专员</option>
            <option value="UI设计师">UI设计师</option>
            <option value="技术支持工程师">技术支持工程师</option>
            <option value="信息技术教师">信息技术教师</option>
            <option value="银行科技管培生">银行科技管培生</option>
            <option value="自动化实施工程师">自动化实施工程师</option>
          </select>
          <small class="field-hint">使用标准岗位方向，智能推荐和职位分类匹配会更准确。</small>
        </label>
        <label class="form-field">
          <span>工作经验</span>
          <select name="jobExperience">
            <option value="0">请选择</option>
            <option value="刚刚参加工作">刚刚参加工作</option>
            <option value="已工作一年">已工作一年</option>
            <option value="已工作二年">已工作二年</option>
            <option value="已工作三年">已工作三年</option>
            <option value="已工作三年以上">已工作三年以上</option>
          </select>
        </label>
      </div>

      <div class="form-actions">
        <button type="submit" class="primary-btn">保存</button>
        <button type="reset" class="outline-btn">清空</button>
      </div>
    </form>

    <aside class="account-side">
      <div class="side-card">
        <h2>完成简历</h2>
        <p>基础信息保存后，可以继续补充教育经历、项目经验、照片和附件。</p>
      </div>
      <div class="side-card">
        <h2>求职工具</h2>
        <a href="innovation.jsp">智能岗位推荐</a>
        <a href="index.jsp">浏览职位</a>
        <a href="JobApplyServlet?type=myapply">我的申请</a>
      </div>
    </aside>
  </section>
</main>

<jsp:include page="/foot.jsp"></jsp:include>
</body>
</html>
