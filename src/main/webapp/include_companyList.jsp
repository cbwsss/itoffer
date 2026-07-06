<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" errorPage="/error.jsp"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>RTO服务_ITOffer官网</title>
<meta name="renderer" content="ie-stand">
<link href="css/base.css" type="text/css" rel="stylesheet" />
<link href="css/index.css" type="text/css" rel="stylesheet" />
</head>
<body class="tn-page-bg">
  <div id="tn-content">
     <c:forEach items="${pagination.pageData}" var="company">
      <div class="tn-grid">
        <div class="tn-box tn-widget tn-widget-content tn-corner-all it-home-box">
          <div class="tn-box-content tn-widget-content tn-corner-all">
            <div class="it-company-keyimg tn-border-bottom tn-border-gray">
              <a href="CompanyViewServlet?type=select&id=${company.companyId}">
                <img src="recruit/images/${company.companyPic}" width="990">
              </a>
            </div>
            <c:forEach items="${company.jobs}" var="job">
            <div class="it-home-present">
              <div class="it-present-btn">
                <a class="tn-button tn-button-home-apply" href="JobServlet?type=select&jobid=${job.jobId}">
                  <span class="tn-button-text">我要申请</span>
                </a>
              </div>
              <div class="it-present-text" style="padding-left:185px;">
                <div class="it-line01 it-text-bom">
                  <p class="it-text-tit">职位</p>
                  <p class="it-line01 it-text-explain">
                    <span class="tn-icon it-home-arrow"></span>
                    <span class="tn-helper-right tn-action">
                      <a href="CompanyViewServlet?type=select&id=${company.companyId}"
                         class="tn-button tn-corner-all tn-button-text-only tn-button-semidlong">
                        <span class="tn-button-text">更多职位</span>
                      </a>
                    </span>
                    <b>${job.jobName}</b>
                  </p>
                </div>
                <div class="it-line01 it-text-top">
                  <p class="it-text-tit">薪资</p>
                  <p class="it-line01 it-text-explain">
                    <span class="tn-icon it-home-arrow"></span>
                    <b>${job.jobSalary}</b>
                  </p>
                </div>
              </div>
              <div class="it-present-text">
                <div class="it-line01 it-text-bom">
                  <p class="it-text-tit">到期时间</p>
                  <p class="it-line01 it-text-explain">
                    <span class="tn-icon it-home-arrow"></span>
                    <b>${job.jobEnddate}</b>
                  </p>
                </div>
                <div class="it-line01 it-text-top">
                  <p class="it-text-tit">工作地区</p>
                  <p class="it-line01 it-text-explain">
                    <span class="tn-icon it-home-arrow"></span>
                    <b>${job.jobArea}</b>
                  </p>
                </div>
              </div>
            </div>
            </c:forEach>
          </div>
        </div>
      </div>
      </c:forEach>
      <div class="page01">
        <div class="page02">&nbsp;</div>
        <div class="page03"><a href="index.jsp?type=pageList&pageNo=1">首页</a></div>
        <c:if test="${pagination.hasPreviousPage}">
          <div class="page03"><a href="index.jsp?type=pageList&pageNo=${pagination.pageNo-1}">上一页</a></div>
        </c:if>
        <c:if test="${pagination.hasNextPage}">
          <div class="page03"><a href="index.jsp?type=pageList&pageNo=${pagination.pageNo+1}">下一页</a></div>
        </c:if>
        <div class="page03"><a href="index.jsp?type=pageList&pageNo=${pagination.totalPages}">尾页</a></div>
        <div class="page03">当前是第${pagination.pageNo}页，共${pagination.totalPages}页</div>
      </div>
  </div>
</body>
</html>
