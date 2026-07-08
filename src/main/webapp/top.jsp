<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" errorPage="/error.jsp"%>
<header class="boss-topbar">
  <div class="boss-topbar-inner">
    <a class="boss-brand" href="index.jsp">ITOffer</a>
    <nav class="boss-nav">
      <a href="index.jsp">&#39318;&#39029;</a>
      <a href="index.jsp#campus-jobs">&#32844;&#20301;</a>
      <a href="index.jsp#hot-companies">&#20844;&#21496;</a>
      <a href="index.jsp#campus-showcase">&#26657;&#22253;</a>
      <a href="innovation.jsp">&#26234;&#33021;&#25307;&#32856;</a>
    </nav>
    <div class="boss-user">
      <%
          if (session.getAttribute("SESSION_APPLICANT") == null) {
      %>
      <a href="applicant_login.jsp">&#30331;&#24405;</a>
      <a href="applicant_register.jsp">&#27880;&#20876;</a>
      <%
          } else {
      %>
      <a href="ResumeBasicinfoServlet?type=select">${sessionScope.SESSION_APPLICANT.applicantEmail}</a>
      <a href="ApplicantLogoutServlet">&#36864;&#20986;</a>
      <%
          }
      %>
    </div>
  </div>
</header>
