<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.qst.itoffer.bean.User" %>
<%@ page import="java.util.List" %>
<!doctype html>
<html>
<head>
<meta charset="utf-8">
<title>后台用户列表</title>
<link href="../css/manageadmin.css" rel="stylesheet" type="text/css" />
<script type="text/javascript">
function confirmDel(param) {
  if (window.confirm("确定删除该后台用户吗？")) {
    document.location = "../UserServlet?type=deleteSelect&userId=" + param;
  }
}
</script>
</head>
<body>
<jsp:useBean id="pagination" class="com.qst.itoffer.bean.UserPageBean" scope="request">
  <jsp:setProperty name="pagination" property="pageSize" value="10" />
  <jsp:setProperty name="pagination" property="pageNo" value="1" />
</jsp:useBean>
<jsp:setProperty name="pagination" property="pageNo" param="pageNo" />

<div class="place"><span>位置：</span>
  <ul class="placeul">
    <li><a href="#">首页</a></li>
    <li><a href="#">后台用户列表</a></li>
  </ul>
</div>
<div class="rightinfo">
  <div class="tools">
    <ul class="toolbar">
      <li class="click"><span><img src="../images/t01.png" /></span><a href="userAdd.html">添加</a></li>
    </ul>
    <iframe src="userSearch.html" scrolling="no" frameborder="0" width="400" height="42"></iframe>
  </div>
  <table class="imgtable">
    <thead>
      <tr>
        <th><input name="" type="checkbox" value="" /></th>
        <th>登录名</th>
        <th>真实姓名</th>
        <th>Email</th>
        <th>用户角色</th>
        <th>数据范围</th>
        <th>状态</th>
        <th>操作</th>
      </tr>
    </thead>
    <tbody>
    <%
        List<User> list = pagination.getPageData();
        if (list != null) {
            for (User user : list) {
                String roleName = "运营用户";
                String scopeName = "简历与运营数据";
                if (user.getUserRole() == 2) {
                    roleName = "企业管理员";
                    scopeName = user.getUserCompanyId() > 0 ? "企业ID " + user.getUserCompanyId() : "未绑定企业";
                } else if (user.getUserRole() == 3) {
                    roleName = "系统管理员";
                    scopeName = "全平台";
                }
    %>
      <tr height="50px">
        <td><input name="" type="checkbox" value="" /></td>
        <td><%=user.getUserLogname()%></td>
        <td><%=user.getUserRealname()%></td>
        <td><%=user.getUserEmail()%></td>
        <td><%=roleName%></td>
        <td><%=scopeName%></td>
        <td><%=user.getUserState() == 1 ? "启用" : "禁用"%></td>
        <td>
          <a href="../UserServlet?type=updateSelect&userId=<%=user.getUserId()%>" class="tablelink">修改</a>
          &nbsp;&nbsp;
          <a href="javascript:confirmDel(<%=user.getUserId()%>);" class="tablelink">删除</a>
        </td>
      </tr>
    <%
            }
        }
    %>
    </tbody>
  </table>
  <div class="pagin">
    <div class="message">共 <i class="blue"><jsp:getProperty property="totalPages" name="pagination"/></i> 页，
      当前第 <i class="blue"><jsp:getProperty property="pageNo" name="pagination"/></i> 页</div>
    <ul class="paginList">
      <li class="paginItem"><a href="userList.jsp?pageNo=1">首页</a></li>
      <% if (pagination.isHasPreviousPage()) { %>
      <li class="paginItem"><a href="userList.jsp?pageNo=<%=pagination.getPageNo() - 1%>">上一页<span class="pagepre"></span></a></li>
      <% } %>
      <% if (pagination.isHasNextPage()) { %>
      <li class="paginItem"><a href="userList.jsp?pageNo=<%=pagination.getPageNo() + 1%>">下一页<span class="pagenxt"></span></a></li>
      <% } %>
      <li class="paginItem"><a href="userList.jsp?pageNo=<%=pagination.getTotalPages()%>">尾页</a></li>
    </ul>
  </div>
</div>
</body>
</html>
