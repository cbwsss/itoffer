<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" errorPage="/error.jsp"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<div class="boss-home">
  <section class="boss-search-zone">
    <div class="boss-search-inner">
      <div class="boss-channel-tabs">
        <button class="active" type="button" data-job-channel="campus">&#26657;&#25307;</button>
        <button type="button" data-job-channel="intern">&#23454;&#20064;</button>
        <button type="button" data-job-channel="social">&#31038;&#25307;</button>
        <button type="button" data-job-channel="parttime">&#20860;&#32844;</button>
      </div>
      <form class="boss-main-search" id="bossSearchForm" action="index.jsp" method="get">
        <button class="search-type" type="button" id="searchTypeButton" data-search-type="all">&#32844;&#20301;&#31867;&#22411;</button>
        <div class="search-type-menu" id="searchTypeMenu">
          <button type="button" data-search-type="all">&#20840;&#37096;&#31867;&#22411;</button>
          <button type="button" data-search-type="tech">&#25216;&#26415;&#30740;&#21457;</button>
          <button type="button" data-search-type="product">&#20135;&#21697;&#36816;&#33829;</button>
          <button type="button" data-search-type="data">&#25968;&#25454;&#20998;&#26512;</button>
          <button type="button" data-search-type="support">&#23454;&#26045;&#36816;&#32500;</button>
        </div>
        <input type="text" name="keyword" value="${pagination.keyword}" placeholder="&#25628;&#32034;&#32844;&#20301;&#12289;&#20844;&#21496;">
        <button type="submit" class="search-submit">&#25628;&#32034;</button>
      </form>
    </div>
  </section>

  <section id="campus-showcase" class="campus-showcase">
    <div class="filter-card">
      <div class="filter-tabs">
        <button class="active" type="button" data-filter-mode="major">&#25353;&#19987;&#19994;&#31579;&#36873;</button>
        <button type="button" data-filter-mode="role">&#25353;&#32844;&#31867;&#31579;&#36873;</button>
      </div>
      <div class="major-grid" id="filterOptionGrid">
        <button type="button" data-filter-value="computer">&#35745;&#31639;&#26426;</button>
        <button type="button" data-filter-value="software">&#36719;&#20214;</button>
        <button class="active" type="button" data-filter-value="education">&#25945;&#32946;&#23398;</button>
        <button type="button" data-filter-value="ai">&#20154;&#24037;&#26234;&#33021;</button>
        <button type="button" data-filter-value="electronics">&#30005;&#23376;&#20449;&#24687;</button>
        <button type="button" data-filter-value="data">&#25968;&#25454;&#31185;&#23398;</button>
        <button type="button" data-filter-value="management">&#31649;&#29702;&#23398;</button>
        <button type="button" data-filter-value="economics">&#32463;&#27982;&#23398;</button>
        <button type="button" data-filter-value="design">&#35774;&#35745;&#23398;</button>
        <button type="button" data-filter-value="math">&#25968;&#23398;</button>
        <button type="button" data-filter-value="communication">&#36890;&#20449;&#24037;&#31243;</button>
        <button type="button" data-filter-value="automation">&#33258;&#21160;&#21270;</button>
      </div>
    </div>
    <div class="banner-grid">
      <button class="hero-banner" type="button" data-promo="campus"><img src="images/job-campus-main.svg" alt="Campus"></button>
      <button class="side-banner" type="button" data-promo="java"><img src="images/job-ad-java.svg" alt="Java"></button>
      <button class="small-banner teal" type="button" data-promo="online">&#32593;&#32476;&#32852;&#21512;&#25307;&#32856;</button>
      <button class="small-banner amber" type="button" data-promo="data">&#25968;&#25454;&#20998;&#26512;&#31934;&#36873;</button>
      <button class="small-banner mint" type="button" data-promo="product">&#20135;&#21697;&#36816;&#33829;&#19987;&#22330;</button>
    </div>
  </section>

  <section id="campus-jobs" class="boss-section">
    <div class="section-head">
      <h2>&#28909;&#38376;&#26657;&#25307;</h2>
      <div class="section-tabs">
        <button class="active" type="button" data-job-category="all">&#32508;&#21512;</button>
        <button type="button" data-job-category="trainee">&#31649;&#22521;&#29983;</button>
        <button type="button" data-job-category="teacher">&#25945;&#24072;</button>
        <button type="button" data-job-category="bank">&#38134;&#34892;</button>
        <button type="button" data-job-category="state">&#22269;&#20225;</button>
        <button type="button" data-job-category="foreign">&#22806;&#20225;</button>
      </div>
    </div>
    <div class="job-result-meta" id="jobResultMeta">&#24050;&#20026;&#20320;&#25512;&#33616;&#28909;&#38376;&#26657;&#25307;&#32844;&#20301;</div>
    <div class="job-grid" id="interactiveJobGrid">
      <c:forEach items="${pagination.pageData}" var="company">
        <c:forEach items="${company.jobs}" var="job">
          <article class="campus-job-card">
            <a class="campus-job-link" href="JobServlet?type=select&jobid=${job.jobId}">
              <div class="job-title-row">
                <h3>${job.jobName}</h3>
                <strong>${job.jobSalary}</strong>
              </div>
              <div class="job-tags">
                <span>${job.jobArea}</span>
                <span>&#26657;&#25307;</span>
                <span>&#26412;&#31185;</span>
                <span>IT&#20114;&#32852;&#32593;</span>
              </div>
              <div class="job-company-row">
                <span class="company-mark">IT</span>
                <span class="company-text">${company.companyName}</span>
                <em>${company.companyType}</em>
              </div>
            </a>
          </article>
        </c:forEach>
      </c:forEach>
      <c:if test="${empty pagination.pageData}">
        <article class="campus-job-card">
          <div class="campus-job-link">
            <div class="job-title-row"><h3>&#27809;&#26377;&#25214;&#21040;&#21305;&#37197;&#30340;&#32844;&#20301;</h3><strong>--</strong></div>
            <div class="job-tags"><span>&#25442;&#19968;&#20010;&#20851;&#38190;&#35789;</span><span>&#25110;&#26597;&#30475;&#25512;&#33616;&#32844;&#20301;</span></div>
            <div class="job-company-row"><span class="company-mark">IT</span><span class="company-text">ITOffer</span></div>
          </div>
        </article>
      </c:if>
    </div>
  </section>

  <section id="hot-companies" class="boss-section">
    <div class="section-head">
      <h2>&#28909;&#38376;&#20844;&#21496;</h2>
      <div class="section-tabs city-tabs">
        <button class="active" type="button" data-company-city="beijing">&#21271;&#20140;</button>
        <button type="button" data-company-city="shanghai">&#19978;&#28023;</button>
        <button type="button" data-company-city="guangzhou">&#24191;&#24030;</button>
        <button type="button" data-company-city="shenzhen">&#28145;&#22323;</button>
        <button type="button" data-company-city="all">&#20840;&#22269;</button>
      </div>
    </div>
    <div class="company-grid" id="interactiveCompanyGrid">
      <article class="hot-company-card">
        <div class="company-card-head"><span class="logo blue">B</span><div><h3>&#30334;&#24230;</h3><p><span>&#24050;&#19978;&#24066;</span><span>10000&#20154;&#20197;&#19978;</span><span>&#20114;&#32852;&#32593;</span></p></div><em>&#26657;&#25307;</em></div>
        <p class="welfare">&#24377;&#24615;&#24037;&#20316;&#12289;&#39184;&#34917;&#12289;&#20132;&#36890;&#34917;&#21161;&#12289;&#33410;&#26085;&#31119;&#21033;&#12289;&#25104;&#38271;&#31354;&#38388;&#22823;...</p>
        <div class="company-actions"><button type="button" data-company-action="campus" data-company-name="&#30334;&#24230;">&#26657;&#25307;&#32844;&#20301;</button><button type="button" data-company-action="intern" data-company-name="&#30334;&#24230;">&#23454;&#20064;&#32844;&#20301;</button><button type="button" data-company-action="review" data-company-name="&#30334;&#24230;">&#20844;&#21496;&#35780;&#20215;</button></div>
      </article>
      <article class="hot-company-card">
        <div class="company-card-head"><span class="logo red">J</span><div><h3>&#20140;&#19996;&#38598;&#22242;</h3><p><span>&#24050;&#19978;&#24066;</span><span>10000&#20154;&#20197;&#19978;</span><span>&#30005;&#23376;&#21830;&#21153;</span></p></div><em>&#26657;&#25307;</em></div>
        <p class="welfare">&#20116;&#38505;&#19968;&#37329;&#12289;&#34917;&#20805;&#21307;&#30103;&#12289;&#23450;&#26399;&#20307;&#26816;&#12289;&#24180;&#32456;&#22870;&#12289;&#32929;&#31080;&#26399;&#26435;...</p>
        <div class="company-actions"><button type="button" data-company-action="campus" data-company-name="&#20140;&#19996;&#38598;&#22242;">&#26657;&#25307;&#32844;&#20301;</button><button type="button" data-company-action="intern" data-company-name="&#20140;&#19996;&#38598;&#22242;">&#23454;&#20064;&#32844;&#20301;</button><button type="button" data-company-action="review" data-company-name="&#20140;&#19996;&#38598;&#22242;">&#20844;&#21496;&#35780;&#20215;</button></div>
      </article>
      <article class="hot-company-card">
        <div class="company-card-head"><span class="logo orange">A</span><div><h3>&#38463;&#37324;&#24052;&#24052;&#38598;&#22242;</h3><p><span>&#24050;&#19978;&#24066;</span><span>10000&#20154;&#20197;&#19978;</span><span>&#20114;&#32852;&#32593;</span></p></div><em>&#26657;&#25307;</em></div>
        <p class="welfare">&#22242;&#38431;&#27675;&#22260;&#22909;&#12289;&#25216;&#26415;&#25104;&#38271;&#24555;&#12289;&#21592;&#24037;&#26053;&#28216;&#12289;&#38271;&#26399;&#28608;&#21169;...</p>
        <div class="company-actions"><button type="button" data-company-action="campus" data-company-name="&#38463;&#37324;&#24052;&#24052;&#38598;&#22242;">&#26657;&#25307;&#32844;&#20301;</button><button type="button" data-company-action="intern" data-company-name="&#38463;&#37324;&#24052;&#24052;&#38598;&#22242;">&#23454;&#20064;&#32844;&#20301;</button><button type="button" data-company-action="review" data-company-name="&#38463;&#37324;&#24052;&#24052;&#38598;&#22242;">&#20844;&#21496;&#35780;&#20215;</button></div>
      </article>
      <article class="hot-company-card">
        <div class="company-card-head"><span class="logo green">N</span><div><h3>&#32593;&#26131;</h3><p><span>&#24050;&#19978;&#24066;</span><span>10000&#20154;&#20197;&#19978;</span><span>&#20114;&#32852;&#32593;</span></p></div><em>&#26657;&#25307;</em></div>
        <p class="welfare">&#20116;&#38505;&#19968;&#37329;&#12289;&#20840;&#21220;&#22870;&#12289;&#24180;&#32456;&#22870;&#12289;&#24102;&#34218;&#24180;&#20551;&#12289;&#20813;&#36153;&#29677;&#36710;...</p>
        <div class="company-actions"><button type="button" data-company-action="campus" data-company-name="&#32593;&#26131;">&#26657;&#25307;&#32844;&#20301;</button><button type="button" data-company-action="intern" data-company-name="&#32593;&#26131;">&#23454;&#20064;&#32844;&#20301;</button><button type="button" data-company-action="review" data-company-name="&#32593;&#26131;">&#20844;&#21496;&#35780;&#20215;</button></div>
      </article>
    </div>
    <div class="company-action-output" id="companyActionOutput" hidden></div>
  </section>

  <section class="resume-template-section">
    <div class="resume-copy">
      <h2>&#31616;&#21382;&#27169;&#26495;</h2>
      <h3>&#28023;&#37327;&#31616;&#21382;&#27169;&#26495;</h3>
      <p>&#25171;&#21160;&#20225;&#19994;&#30340;&#19987;&#19994;&#31616;&#21382;&#65292;&#31163;&#39640;&#34218;&#21482;&#24046;&#19968;&#20221;&#28165;&#26224;&#34920;&#36798;&#12290;</p>
      <a href="ResumeBasicinfoServlet?type=select">&#31435;&#21363;&#21046;&#20316;</a>
    </div>
    <img src="images/resume-template-banner.svg" alt="Resume templates">
  </section>
</div>
