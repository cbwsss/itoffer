<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" errorPage="/error.jsp"%>
<%@ page import="com.qst.itoffer.bean.Company,com.qst.itoffer.bean.Job"%>
<!DOCTYPE html>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>&#32844;&#20301;&#35814;&#24773; - ITOffer</title>
<link href="css/base.css?v=20260708d" type="text/css" rel="stylesheet">
<link href="css/job.css?v=20260708d" type="text/css" rel="stylesheet">
</head>
<body class="job-detail-page">
<jsp:include page="../top.jsp"></jsp:include>
<%
Job job = (Job) request.getAttribute("job");
Company company = (Company) request.getAttribute("company");
String jobId = job == null ? "" : String.valueOf(job.getJobId());
String companyId = company == null ? "" : String.valueOf(company.getCompanyId());
String companyName = company == null || company.getCompanyName() == null ? "企业信息" : company.getCompanyName();
%>

<main class="boss-detail">
  <section class="detail-hero">
    <div class="detail-hero-inner">
      <div class="detail-title-block">
        <div class="detail-breadcrumb"><a href="index.jsp">&#32844;&#20301;&#39318;&#39029;</a> / &#32844;&#20301;&#35814;&#24773;</div>
        <h1><%=job == null ? "" : job.getJobName()%></h1>
        <div class="detail-meta">
          <span><%=job == null ? "" : job.getJobArea()%></span>
          <span>&#25307; <%=job == null ? "" : job.getJobHiringnum()%> &#20154;</span>
          <span>&#25130;&#27490; <%=job == null ? "" : job.getJobEnddate()%></span>
        </div>
      </div>
      <div class="detail-salary-block">
        <strong><%=job == null ? "" : job.getJobSalary()%></strong>
        <a class="detail-apply-btn" href="JobApplyServlet?type=apply&jobid=<%=jobId%>">&#31435;&#21363;&#25237;&#36882;</a>
      </div>
    </div>
  </section>

  <div class="detail-layout">
    <article class="detail-main">
      <section class="detail-panel">
        <h2>&#32844;&#20301;&#25551;&#36848;</h2>
        <div class="job-description">
          <%=job == null || job.getJobDesc() == null ? "暂无职位描述。" : job.getJobDesc()%>
        </div>
      </section>

      <section class="detail-panel">
        <h2>&#32844;&#20301;&#20142;&#28857;</h2>
        <div class="detail-tags">
          <span>IT&#23703;&#20301;</span>
          <span>&#22312;&#32447;&#25237;&#36882;</span>
          <span>&#20225;&#19994;&#35748;&#35777;</span>
          <span>&#31616;&#21382;&#30452;&#36798;</span>
        </div>
      </section>
    </article>

    <aside class="detail-aside">
      <section class="company-panel">
        <div class="company-logo-large"><span>IT</span></div>
        <h3><%=companyName%></h3>
        <p><%=company == null ? "" : company.getCompanyType()%> · <%=company == null ? "" : company.getCompanySize()%></p>
        <p><%=company == null ? "" : company.getCompanyArea()%></p>
        <a href="CompanyViewServlet?type=select&id=<%=companyId%>" target="_blank">&#26597;&#30475;&#20844;&#21496;&#20027;&#39029;</a>
      </section>

      <section class="detail-panel quick-panel">
        <h2>&#27714;&#32844;&#24037;&#20855;</h2>
        <a href="ResumeBasicinfoServlet?type=select">&#23436;&#21892;&#25105;&#30340;&#31616;&#21382;</a>
        <a href="applicant/jobApply.jsp">&#26597;&#30475;&#25237;&#36882;&#35760;&#24405;</a>
        <a href="innovation.jsp">&#26234;&#33021;&#32844;&#20301;&#21305;&#37197;</a>
      </section>
    </aside>
  </div>
</main>

<jsp:include page="/foot.jsp"></jsp:include>
</body>
</html>
