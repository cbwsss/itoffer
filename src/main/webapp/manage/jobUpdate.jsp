<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<fmt:formatDate value="${requestScope.job.jobEnddate}" pattern="yyyy-MM-dd'T'HH:mm" var="formattedEndDate"/>
<!doctype html>
<html>
<head>
<meta charset="utf-8">
<title>修改职位</title>
<base href="<%=request.getContextPath()%>/"/>
<link href="css/manageadmin.css" rel="stylesheet" type="text/css" />
</head>
<body>
<div class="place"><span>位置：</span><ul class="placeul"><li><a href="manage/adminInsight.jsp">后台首页</a></li><li>修改职位</li></ul></div>
<div class="formbody">
  <div class="usual">
    <form action="JobServlet" method="post">
      <input type="hidden" name="type" value="update"/>
      <input type="hidden" name="jobId" value="${requestScope.job.jobId}"/>
      <ul class="forminfo">
        <li><label>所属企业<b>*</b></label>
          <c:choose>
            <c:when test="${requestScope.scopedCompanyId > 0}">
              <span style="display:inline-block;padding:8px 12px;">${requestScope.job.company.companyName}</span>
              <input type="hidden" name="companyId" value="${requestScope.job.company.companyId}"/>
            </c:when>
            <c:otherwise>
              <select name="companyId" class="select3" required="required">
                <c:forEach items="${requestScope.companylist}" var="company">
                  <option value="${company.companyId}" <c:if test="${company.companyId == requestScope.job.company.companyId}">selected="selected"</c:if>>${company.companyName}</option>
                </c:forEach>
              </select>
            </c:otherwise>
          </c:choose>
        </li>
        <li><label>职位名称<b>*</b></label><input name="jobName" type="text" value="${requestScope.job.jobName}" class="dfinput" style="width:518px" required="required"/></li>
        <li><label>招聘人数<b>*</b></label><input name="jobHiringnum" type="number" min="0" value="${requestScope.job.jobHiringnum}" class="dfinput" style="width:160px" required="required"/></li>
        <li><label>薪资范围<b>*</b></label><input name="jobSalary" type="text" value="${requestScope.job.jobSalary}" class="dfinput" style="width:300px" required="required"/></li>
        <li><label>工作地点<b>*</b></label><input name="jobArea" type="text" value="${requestScope.job.jobArea}" class="dfinput" style="width:300px" required="required"/></li>
        <li><label>结束日期<b>*</b></label><input name="jobEnddate" type="datetime-local" value="${formattedEndDate}" class="dfinput" style="width:250px" required="required"/></li>
        <li><label>招聘状态</label><select name="jobState" class="select3"><option value="1" <c:if test="${requestScope.job.jobState == 1}">selected="selected"</c:if>>招聘中</option><option value="2" <c:if test="${requestScope.job.jobState == 2}">selected="selected"</c:if>>已暂停</option><option value="3" <c:if test="${requestScope.job.jobState == 3}">selected="selected"</c:if>>已结束</option></select></li>
        <li><label>职位描述</label><textarea name="jobDesc" class="dfinput" style="width:518px;height:120px;">${requestScope.job.jobDesc}</textarea></li>
        <li><label>&nbsp;</label><input type="submit" class="btn" value="修改"/></li>
      </ul>
    </form>
  </div>
</div>
</body>
</html>
