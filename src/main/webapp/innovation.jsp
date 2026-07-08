<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" errorPage="/error.jsp"%>
<%@ page import="java.util.Collections"%>
<%@ page import="java.util.List"%>
<%@ page import="com.qst.itoffer.bean.Applicant"%>
<%@ page import="com.qst.itoffer.innovation.ApplicationRanking"%>
<%@ page import="com.qst.itoffer.innovation.DashboardStats"%>
<%@ page import="com.qst.itoffer.innovation.InnovationService"%>
<%@ page import="com.qst.itoffer.innovation.JobInsight"%>
<%@ page import="com.qst.itoffer.innovation.MatchResult"%>
<%@ page import="com.qst.itoffer.innovation.ResumeCompleteness"%>
<%@ page import="com.qst.itoffer.innovation.SalaryInsight"%>
<%@ page import="com.qst.itoffer.innovation.SkillGapReport"%>
<%@ page import="com.qst.itoffer.innovation.TopItem"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme() + "://"
        + request.getServerName() + ":" + request.getServerPort()
        + path + "/";

InnovationService innovationService = new InnovationService();
Applicant applicant = (Applicant) session.getAttribute("SESSION_APPLICANT");
boolean loggedIn = applicant != null;
int applicantId = loggedIn ? applicant.getApplicantId() : 0;

DashboardStats stats = innovationService.dashboardStats();
ResumeCompleteness completeness = loggedIn
        ? innovationService.resumeCompletenessByApplicantId(applicantId)
        : new ResumeCompleteness();
List<MatchResult> recommendations = loggedIn
        ? innovationService.recommendJobs(applicantId, 6)
        : Collections.<MatchResult>emptyList();
SkillGapReport skillGap = loggedIn
        ? innovationService.analyzeSkillGap(applicantId)
        : new SkillGapReport();
List<JobInsight> jobInsights = innovationService.analyzeJobInsights(6);
List<SalaryInsight> salaryInsights = innovationService.analyzeSalaryInsights(6);
List<ApplicationRanking> rankings = innovationService.rankApplications(null, null, 8);
%>
<!DOCTYPE html>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>&#26234;&#33021;&#25307;&#32856;&#20013;&#24515; - ITOffer</title>
<base href="<%=basePath%>">
<link href="css/base.css?v=20260708f" type="text/css" rel="stylesheet">
<link href="css/innovation.css?v=20260708f" type="text/css" rel="stylesheet">
</head>
<body class="innovation-page">
<jsp:include page="top.jsp"></jsp:include>

<main class="innovation-shell">
  <section class="innovation-hero">
    <div>
      <p class="innovation-eyebrow">AI Recruiting Center</p>
      <h1>&#26234;&#33021;&#25307;&#32856;&#20013;&#24515;</h1>
      <p>&#32852;&#21512;&#31616;&#21382;&#23436;&#25972;&#24230;&#12289;&#32844;&#20301;&#28909;&#24230;&#12289;&#25237;&#36882;&#25968;&#25454;&#21644;&#25216;&#33021;&#24046;&#36317;&#65292;&#24110;&#20320;&#26356;&#24555;&#25214;&#21040;&#21512;&#36866;&#23703;&#20301;&#12290;</p>
      <div class="innovation-actions">
        <a href="index.jsp#campus-jobs">&#26597;&#30475;&#32844;&#20301;</a>
        <a href="ResumeBasicinfoServlet?type=select">&#23436;&#21892;&#31616;&#21382;</a>
      </div>
    </div>
    <div class="ai-visual">
      <span>AI</span>
      <strong><%=loggedIn ? applicant.getApplicantEmail() : "Guest"%></strong>
    </div>
  </section>

  <section class="innovation-stats-modern">
    <article><strong><%=stats.getJobCount()%></strong><span>&#32844;&#20301;&#25968;</span></article>
    <article><strong><%=stats.getResumeCount()%></strong><span>&#31616;&#21382;&#25968;</span></article>
    <article><strong><%=stats.getApplicationCount()%></strong><span>&#25237;&#36882;&#25968;</span></article>
    <article><strong><%=stats.getCompanyCount()%></strong><span>&#20225;&#19994;&#25968;</span></article>
  </section>

  <section class="innovation-tabs">
    <button class="active" type="button" data-panel-target="overview">&#26234;&#33021;&#27010;&#35272;</button>
    <button type="button" data-panel-target="recommend">&#23703;&#20301;&#25512;&#33616;</button>
    <button type="button" data-panel-target="market">&#24066;&#22330;&#20998;&#26512;</button>
    <button type="button" data-panel-target="ranking">&#25237;&#36882;&#25490;&#34892;</button>
  </section>

  <section class="innovation-panel active" data-panel="overview">
    <div class="innovation-grid-modern">
      <article class="innovation-card-modern">
        <div class="card-title"><h2>&#31616;&#21382;&#23436;&#25972;&#24230;</h2><span><%=loggedIn ? completeness.getLevel() : "Login"%></span></div>
        <div class="score-ring" data-score="<%=loggedIn ? completeness.getScore() : 0%>"><strong><%=loggedIn ? completeness.getScore() : 0%></strong></div>
        <p><%=loggedIn ? "系统已读取当前账号简历，建议继续补齐缺失项。" : "登录后系统会自动读取你的简历并计算完整度。"%></p>
        <div class="tag-row">
        <%
        if (loggedIn && !completeness.getMissingItems().isEmpty()) {
            for (String item : completeness.getMissingItems()) {
        %>
          <span><%=item%></span>
        <%
            }
        } else {
        %>
          <span>&#22522;&#26412;&#20449;&#24687;</span><span>&#25945;&#32946;&#32463;&#21382;</span><span>&#39033;&#30446;&#32463;&#39564;</span>
        <%
        }
        %>
        </div>
      </article>

      <article class="innovation-card-modern">
        <div class="card-title"><h2>&#23436;&#25972;&#24230;&#20998;&#24067;</h2><span>Resume</span></div>
        <div class="bar-list">
        <%
        for (TopItem item : stats.getResumeCompletenessDistribution()) {
        %>
          <div><span><%=item.getName()%></span><b style="width:<%=Math.min(100, item.getValue() * 18)%>%"></b><em><%=item.getValue()%></em></div>
        <%
        }
        %>
        </div>
      </article>

      <article class="innovation-card-modern wide">
        <div class="card-title"><h2>&#25216;&#33021;&#24046;&#36317;&#24314;&#35758;</h2><span>Skill Gap</span></div>
        <p><%=loggedIn ? "目标方向：" + skillGap.getTargetDirection() : "登录后会根据简历分析已具备技能与建议补充技能。"%></p>
        <div class="tag-row">
        <%
        if (loggedIn && !skillGap.getMissingSkills().isEmpty()) {
            for (String skill : skillGap.getMissingSkills()) {
        %>
          <span><%=skill%></span>
        <%
            }
        } else {
        %>
          <span>Java</span><span>SQL</span><span>项目表达</span><span>数据分析</span>
        <%
        }
        %>
        </div>
      </article>
    </div>
  </section>

  <section class="innovation-panel" data-panel="recommend">
    <div class="panel-toolbar">
      <h2>&#26234;&#33021;&#23703;&#20301;&#25512;&#33616;</h2>
      <button type="button" id="refreshRecommend">&#25442;&#19968;&#25209;</button>
    </div>
    <div class="recommend-grid" id="recommendGrid">
    <%
    if (!loggedIn || recommendations.isEmpty()) {
    %>
      <article class="recommend-card"><h3>&#35831;&#20808;&#30331;&#24405;&#24182;&#23436;&#21892;&#31616;&#21382;</h3><p>&#31995;&#32479;&#20250;&#26681;&#25454;&#31616;&#21382;&#33258;&#21160;&#25512;&#33616;&#23703;&#20301;&#12290;</p><a href="applicant_login.jsp">&#21435;&#30331;&#24405;</a></article>
    <%
    } else {
        for (MatchResult result : recommendations) {
            String jobName = result.getJob() == null ? "" : result.getJob().getJobName();
            int jobId = result.getJob() == null ? 0 : result.getJob().getJobId();
    %>
      <article class="recommend-card">
        <strong><%=result.getScore()%></strong>
        <h3><%=jobName%></h3>
        <div class="tag-row">
        <%
        for (String reason : result.getReasons()) {
        %>
          <span><%=reason%></span>
        <%
        }
        %>
        </div>
        <a href="JobServlet?type=select&jobid=<%=jobId%>">&#26597;&#30475;&#32844;&#20301;</a>
      </article>
    <%
        }
    }
    %>
    </div>
  </section>

  <section class="innovation-panel" data-panel="market">
    <div class="market-grid">
      <article class="innovation-card-modern">
        <div class="card-title"><h2>&#32844;&#20301;&#28909;&#24230;&#20998;&#26512;</h2><button type="button" id="sortHeat">&#25353;&#28909;&#24230;&#25490;&#24207;</button></div>
        <ul class="insight-list" id="heatList">
        <%
        for (JobInsight insight : jobInsights) {
            String jobName = insight.getJob() == null ? "" : insight.getJob().getJobName();
        %>
          <li data-score="<%=insight.getHeatScore()%>"><b><%=insight.getHeatScore()%></b><span><%=jobName%></span><em><%=insight.getCompetitionLevel()%></em></li>
        <%
        }
        %>
        </ul>
      </article>
      <article class="innovation-card-modern">
        <div class="card-title"><h2>&#34218;&#36164;&#31454;&#20105;&#21147;</h2><span>Salary</span></div>
        <ul class="insight-list">
        <%
        for (SalaryInsight salaryInsight : salaryInsights) {
            String jobName = salaryInsight.getJob() == null ? "" : salaryInsight.getJob().getJobName();
        %>
          <li><b><%=salaryInsight.getMonthlySalary()%></b><span><%=jobName%></span><em><%=salaryInsight.getSalaryLevel()%></em></li>
        <%
        }
        %>
        </ul>
      </article>
    </div>
  </section>

  <section class="innovation-panel" data-panel="ranking">
    <div class="panel-toolbar">
      <h2>&#20225;&#19994;&#31471;&#25237;&#36882;&#25490;&#34892;</h2>
      <button type="button" id="toggleRanking">&#21482;&#30475;&#39640;&#20998;</button>
    </div>
    <table class="ranking-table" id="rankingTable">
      <tr><th>#</th><th>&#23703;&#20301;</th><th>&#27714;&#32844;&#32773;</th><th>&#21305;&#37197;&#20998;</th><th>&#25237;&#36882;&#26102;&#38388;</th></tr>
    <%
    int index = 1;
    for (ApplicationRanking ranking : rankings) {
        String jobName = ranking.getJob() == null ? "" : ranking.getJob().getJobName();
        String realName = ranking.getResume() == null ? "" : ranking.getResume().getRealName();
        int score = ranking.getMatch() == null ? 0 : ranking.getMatch().getScore();
    %>
      <tr data-score="<%=score%>"><td><%=index++%></td><td><%=jobName%></td><td><%=realName%></td><td><%=score%></td><td><%=ranking.getApplication() == null ? "" : ranking.getApplication().getApplyDate()%></td></tr>
    <%
    }
    %>
    </table>
  </section>
</main>

<jsp:include page="/foot.jsp"></jsp:include>
<script src="js/innovation-center.js?v=20260708f"></script>
</body>
</html>
