<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
  <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
  <title>ITOffer后台功能菜单</title>
  <link href="../css/left.css?v=20260709b" rel="stylesheet" type="text/css" />
  <script language="JavaScript" src="${pageContext.request.contextPath}/js/jquery-2.1.3.min.js"></script>
  <script type="text/javascript">
$(function(){
    $(".menuson li").click(function(){
        $(".menuson li.active").removeClass("active");
        $(this).addClass("active");
    });

    $(".title").click(function(){
        var $ul = $(this).next("ul");
        $("dd").find("ul").slideUp();
        if($ul.is(":visible")){
            $(this).next("ul").slideUp();
        }else{
            $(this).next("ul").slideDown();
        }
    });
});

function normalizeMenuHref(value) {
    if (!value) {
        return "";
    }
    var anchor = document.createElement("a");
    anchor.href = value;
    return anchor.pathname.replace(/\\/g, "/") + anchor.search;
}

function activateMenuByHref(href) {
    var target = normalizeMenuHref(href);
    var matched = null;
    $(".menuson a").each(function () {
        var current = normalizeMenuHref(this.getAttribute("href"));
        if (current === target || current.indexOf(target) >= 0 || target.indexOf(current) >= 0) {
            matched = $(this);
            return false;
        }
        return true;
    });
    if (!matched) {
        return;
    }
    $(".menuson li.active").removeClass("active");
    var li = matched.closest("li");
    li.addClass("active");
    $("dd").find("ul").slideUp(0);
    matched.closest("ul").slideDown(0);
}
  </script>
</head>
<body style="background:#f0f9fd;">
<div class="lefttop"><span></span>
  <c:choose>
    <c:when test="${sessionScope.SESSION_USER.userRole == 3}">平台管理菜单</c:when>
    <c:when test="${sessionScope.SESSION_USER.userRole == 2}">企业招聘菜单</c:when>
    <c:otherwise>简历运营菜单</c:otherwise>
  </c:choose>
</div>
<dl class="leftmenu">
  <dd>
    <div class="title"><span><img src="../images/leftico04.png" /></span>智能工作台</div>
    <ul class="menuson">
      <li><cite></cite><a href="adminInsight.jsp" target="rightFrame">智能运营看板</a><i></i></li>
    </ul>
  </dd>

  <c:if test="${sessionScope.SESSION_USER.userRole == 3}">
  <dd>
    <div class="title"><span><img src="../images/leftico01.png" /></span>平台招聘管理</div>
    <ul class="menuson">
      <li><cite></cite><a href="../JobServlet?type=list" target="rightFrame">全平台职位</a><i></i></li>
      <li><cite></cite><a href="jobApplyList.jsp" target="rightFrame">全平台投递</a><i></i></li>
      <li><cite></cite><a href="../CompanyServlet?type=list" target="rightFrame">企业库管理</a><i></i></li>
    </ul>
  </dd>
  <dd>
    <div class="title"><span><img src="../images/leftico03.png" /></span>用户与权限</div>
    <ul class="menuson">
      <li><cite></cite><a href="userList.jsp" target="rightFrame">后台用户管理</a><i></i></li>
      <li><cite></cite><a href="../UserServlet?type=roleCount" target="rightFrame">用户分类统计</a><i></i></li>
      <li><cite></cite><a href="userOnline.jsp" target="rightFrame">在线用户</a><i></i></li>
    </ul>
  </dd>
  <dd>
    <div class="title"><span><img src="../images/leftico04.png" /></span>系统配置</div>
    <ul class="menuson">
      <li><cite></cite><a href="systemParams.jsp" target="rightFrame">系统参数</a><i></i></li>
    </ul>
  </dd>
  </c:if>

  <c:if test="${sessionScope.SESSION_USER.userRole == 2}">
  <dd>
    <div class="title"><span><img src="../images/leftico01.png" /></span>企业招聘处理</div>
    <ul class="menuson">
      <li><cite></cite><a href="jobApplyList.jsp" target="rightFrame">本企业投递</a><i></i></li>
      <li><cite></cite><a href="../JobServlet?type=list" target="rightFrame">本企业职位</a><i></i></li>
      <li><cite></cite><a href="../CompanyServlet?type=list" target="rightFrame">企业资料</a><i></i></li>
    </ul>
  </dd>
  </c:if>

  <c:if test="${sessionScope.SESSION_USER.userRole == 1 || sessionScope.SESSION_USER.userRole == 2 || sessionScope.SESSION_USER.userRole == 3}">
  <dd>
    <div class="title"><span><img src="../images/leftico02.png" /></span>简历服务</div>
    <ul class="menuson">
      <li><cite></cite><a href="../ResumeServlet?type=list" target="rightFrame">简历查询</a><i></i></li>
    </ul>
  </dd>
  </c:if>

  <dd>
    <div class="title"><span><img src="../images/leftico04.png" /></span>
      <a href="passwordUpdate.jsp" target="rightFrame">密码修改</a>
    </div>
  </dd>
</dl>
</body>
</html>
