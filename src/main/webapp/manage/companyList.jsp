<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List,com.qst.itoffer.bean.Company,com.qst.itoffer.bean.CompanyPageBean" %>
<%
String basePath = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + request.getContextPath() + "/";
CompanyPageBean pagination = (CompanyPageBean) request.getAttribute("pagination");
List<Company> list = (List<Company>) request.getAttribute("list");
if (list == null && pagination != null) {
    list = pagination.getPageData();
}
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>企业列表</title>
<base href="<%=basePath%>"/>
<link href="css/manageadmin.css" rel="stylesheet" type="text/css" />
<script type="text/javascript">
function confirmDel(companyId) {
    if (window.confirm("您确定要删除该条数据吗？")) {
        document.location = "CompanyServlet?type=deleteSelect&companyId=" + companyId;
    } else {
        return false;
    }
}
</script>
</head>
<body>
<div class="place"> <span>位置：</span>
  <ul class="placeul">
    <li><a href="#">首页</a></li>
    <li><a href="#">企业列表</a></li>
  </ul>
</div>
<div class="rightinfo">
  <div class="tools">
    <ul class="toolbar">
      <li class="click"><span><img src="images/t01.png" /></span><a href="manage/companyAdd.html">添加</a></li>
      <li class="click"><span><img src="images/t02.png" /></span><a href="#">修改</a></li>
      <li><span><img src="images/t03.png" /></span><a href="#">删除</a></li>
    </ul>
  </div>
  <table class="imgtable">
    <thead>
      <tr>
        <th><input name="" type="checkbox" value="" checked="checked"/></th>
        <th>企业名称</th>
        <th>企业所在地</th>
        <th>企业规模</th>
        <th>企业性质</th>
        <th>招聘状态</th>
        <th>显示排序</th>
        <th>浏览数</th>
        <th>操作</th>
      </tr>
    </thead>
    <tbody>
    <%
    if (list != null) {
        for (Company c : list) {
    %>
      <tr height="50px">
        <td><input name="" type="checkbox" value="" /></td>
        <td><%=c.getCompanyName() %></td>
        <td><%=c.getCompanyArea() %></td>
        <td><%=c.getCompanySize() %></td>
        <td><%=c.getCompanyType() %></td>
        <td><% if (c.getCompanyState() == 1) { %>招聘中
            <% } else if (c.getCompanyState() == 2) { %>已暂停
            <% } else if (c.getCompanyState() == 3) { %>已结束<% } %></td>
        <td><%=c.getCompanySort() %></td>
        <td><%=c.getCompanyViewnum() %></td>
        <td><a href="CompanyServlet?type=updateSelect&companyId=<%=c.getCompanyId() %>" class="tablelink">修改</a>
         &nbsp;&nbsp;<a href="CompanyServlet?type=audit&companyId=<%=c.getCompanyId() %>&companyState=1" class="tablelink">通过</a>
         &nbsp;&nbsp;<a href="CompanyServlet?type=audit&companyId=<%=c.getCompanyId() %>&companyState=2" class="tablelink">暂停</a>
         &nbsp;&nbsp;<a href="CompanyServlet?type=audit&companyId=<%=c.getCompanyId() %>&companyState=3" class="tablelink">结束</a>
         &nbsp;&nbsp;<a href="javascript:confirmDel(<%=c.getCompanyId() %>);" class="tablelink">删除</a></td>
      </tr>
    <%
        }
    }
    %>
    </tbody>
  </table>
  <div class="pagin">
    <div class="message">共 <i class="blue"><%=pagination == null ? 0 : pagination.getTotalPages()%></i> 页，
      当前显示第&nbsp;<i class="blue"><%=pagination == null ? 1 : pagination.getPageNo()%></i> 页</div>
    <ul class="paginList">
      <li class="paginItem"><a href="CompanyServlet?type=list&pageNo=1">首页</a></li>
      <% if (pagination != null && pagination.isHasPreviousPage()) { %>
      <li class="paginItem"><a href="CompanyServlet?type=list&pageNo=<%=pagination.getPageNo() - 1%>">上一页<span class="pagepre"></span></a></li>
      <% } %>
      <% if (pagination != null && pagination.isHasNextPage()) { %>
      <li class="paginItem"><a href="CompanyServlet?type=list&pageNo=<%=pagination.getPageNo() + 1%>">下一页<span class="pagenxt"></span></a></li>
      <% } %>
      <li class="paginItem"><a href="CompanyServlet?type=list&pageNo=<%=pagination == null ? 1 : pagination.getTotalPages()%>">尾页</a></li>
    </ul>
  </div>
</div>
</body>
</html>
