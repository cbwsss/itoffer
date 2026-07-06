<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" errorPage="/error.jsp"%>
<%@ page import="com.qst.itoffer.bean.Company,com.qst.itoffer.bean.Job"%>
<!DOCTYPE html>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>职位详情 - 锐聘网</title>
<link href="css/base.css" type="text/css" rel="stylesheet">
<link href="css/job.css" type="text/css" rel="stylesheet">
</head>
<body>
<jsp:include page="../top.jsp"></jsp:include>
<%
Job job = (Job) request.getAttribute("job");
Company company = (Company) request.getAttribute("company");
%>
<div class="tn-grid">
  <div class="it-com-keyimg">
    <div class="tn-widget-content">
      <img src="recruit/images/<%=company == null ? "" : company.getCompanyPic()%>">
    </div>
  </div>
</div>
<div class="tn-grid">
  <div class="tn-box-content">
    <div class="it-main">
      <div class="it-ctn-heading">
        <div class="it-title-line">
          <span class="it-hover-text"><a href="CompanyViewServlet?type=select&id=<%=company == null ? "" : company.getCompanyId()%>" target="_blank">查看公司信息</a></span>
          <h3><%=job == null ? "" : job.getJobName()%></h3>
        </div>
      </div>
      <div class="job">
        <table class="it-table">
          <tbody>
            <tr>
              <td class="it-table-title">招聘人数：</td>
              <td class="tn-border-rb"><%=job == null ? "" : job.getJobHiringnum()%>人</td>
              <td class="it-table-title">薪资：</td>
              <td class="tn-border-rb"><%=job == null ? "" : job.getJobSalary()%></td>
            </tr>
            <tr>
              <td class="it-table-title">工作地区：</td>
              <td class="tn-border-rb"><%=job == null ? "" : job.getJobArea()%></td>
              <td class="it-table-title">截止日期：</td>
              <td class="tn-border-rb"><%=job == null ? "" : job.getJobEnddate()%></td>
            </tr>
          </tbody>
        </table>
        <div class="it-post-count">
          <div class="it-com-apply">
            <a href="JobApplyServlet?type=apply&jobid=<%=job == null ? "" : job.getJobId()%>" class="tn-button it-smallbutton-apply"></a>
          </div>
          <ul class="tn-text-note it-text-part">
            <li class="jobli"><span class="tn-explain-icon"><span class="tn-icon it-icon-people"></span><span class="tn-icon-text">招聘人数 <span class="it-font-cor"><%=job == null ? "" : job.getJobHiringnum()%></span> 人</span></span></li>
          </ul>
        </div>
        <div class="clear"></div>
        <div class="it-requirements-title">
          <h3 class="it-font-size">职位描述</h3>
        </div>
        <div class="it-post-text">
          <p><%=job == null || job.getJobDesc() == null ? "" : job.getJobDesc()%></p>
        </div>
        <div class="btn_bot">
          <a class="tn-button-secondary" href="CompanyViewServlet?type=select&id=<%=company == null ? "" : company.getCompanyId()%>" target="_blank">
            <span style="color:#1faebc" class="tn-button-text">查看公司信息</span>
          </a>
          <a class="tn-button-secondary" href="JobApplyServlet?type=apply&jobid=<%=job == null ? "" : job.getJobId()%>">
            <span class="tn-button-text">申请此职位</span>
          </a>
        </div>
      </div>
    </div>
    <div class="job_right">
      <div class="it-listbox">
        <div class="it-listbox-header">
          <h3 class="tn-helper-reset">职位分类</h3>
        </div>
        <div class="it-listbox-content">
          <ul>
            <li><span class="tn-icon"></span><a href="#">软件开发工程师</a></li>
            <li><span class="tn-icon"></span><a href="#">.Net软件开发</a></li>
            <li><span class="tn-icon"></span><a href="#">移动客户端开发</a></li>
            <li><span class="tn-icon"></span><a href="#">Java软件开发</a></li>
            <li><span class="tn-icon"></span><a href="#">IT运维工程师</a></li>
          </ul>
        </div>
      </div>
    </div>
    <div class="clear"></div>
  </div>
</div>
<jsp:include page="/foot.jsp"></jsp:include>
</body>
</html>
