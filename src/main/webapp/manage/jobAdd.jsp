<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!doctype html>
<html>
<head>
<meta charset="utf-8">
<title>添加职位</title>
<base href="<%=request.getContextPath()%>/"/>
<link href="css/manageadmin.css" rel="stylesheet" type="text/css" />
</head>
<body>
<div class="place"><span>位置：</span><ul class="placeul"><li><a href="manage/adminInsight.jsp">后台首页</a></li><li>添加职位</li></ul></div>
<div class="formbody">
  <div class="usual">
    <form action="JobServlet" method="post">
      <input type="hidden" name="type" value="add"/>
      <ul class="forminfo">
        <li><label>所属企业<b>*</b></label>
          <c:choose>
            <c:when test="${requestScope.scopedCompanyId > 0}">
              <c:forEach items="${requestScope.companylist}" var="company">
                <span style="display:inline-block;padding:8px 12px;">${company.companyName}</span>
                <input type="hidden" name="companyId" value="${company.companyId}"/>
              </c:forEach>
            </c:when>
            <c:otherwise>
              <select name="companyId" class="select3" required="required">
                <option value="">请选择企业</option>
                <c:forEach items="${requestScope.companylist}" var="company">
                  <option value="${company.companyId}">${company.companyName}</option>
                </c:forEach>
              </select>
            </c:otherwise>
          </c:choose>
        </li>
        <li><label>职位名称<b>*</b></label><input name="jobName" type="text" class="dfinput" style="width:518px" required="required"/></li>
        <li><label>招聘人数<b>*</b></label><input name="jobHiringnum" type="number" min="0" class="dfinput" style="width:160px" required="required"/></li>
        <li><label>薪资范围<b>*</b></label><input name="jobSalary" type="text" class="dfinput" style="width:300px" placeholder="如：10K-18K" required="required"/></li>
        <li><label>工作地点<b>*</b></label><input name="jobArea" type="text" class="dfinput" style="width:300px" required="required"/></li>
        <li><label>结束日期<b>*</b></label><input name="jobEnddate" type="datetime-local" class="dfinput" style="width:250px" required="required"/></li>
        <li><label>招聘状态</label><select name="jobState" class="select3"><option value="1">招聘中</option><option value="2">已暂停</option><option value="3">已结束</option></select></li>
        <li><label>职位描述</label><textarea name="jobDesc" class="dfinput" style="width:518px;height:120px;"></textarea></li>
        <li><label>&nbsp;</label><input type="submit" class="btn" value="添加"/></li>
      </ul>
    </form>
  </div>
</div>
</body>
</html>
