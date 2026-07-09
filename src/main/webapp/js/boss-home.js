(function () {
  var jobs = [
    { id: 1001, title: "Java\u5f00\u53d1\u5de5\u7a0b\u5e08", salary: "10K-18K", company: "\u661f\u6f9c\u4e91\u79d1", city: "\u5317\u4eac", channel: "campus", category: "all", major: "computer", role: "tech", tags: ["\u6821\u62db", "Java", "MySQL"] },
    { id: 1002, title: "\u524d\u7aef\u5f00\u53d1\u5b9e\u4e60\u751f", salary: "180-250/\u5929", company: "\u661f\u6f9c\u4e91\u79d1", city: "\u5317\u4eac", channel: "intern", category: "all", major: "computer", role: "tech", tags: ["\u5b9e\u4e60", "JavaScript", "JSP"] },
    { id: 1003, title: "\u8f6f\u4ef6\u6d4b\u8bd5\u5de5\u7a0b\u5e08", salary: "7K-12K", company: "\u661f\u6f9c\u4e91\u79d1", city: "\u5317\u4eac", channel: "social", category: "all", major: "software", role: "test", tags: ["\u529f\u80fd\u6d4b\u8bd5", "\u56de\u5f52\u6d4b\u8bd5", "\u7f3a\u9677\u8ddf\u8e2a"] },
    { id: 1004, title: "\u4fe1\u606f\u6280\u672f\u6559\u5e08", salary: "9K-15K", company: "\u9752\u79be\u6559\u80b2\u79d1\u6280", city: "\u5317\u4eac", channel: "campus", category: "teacher", major: "education", role: "teacher", tags: ["\u6559\u5e08", "Python\u8bfe\u7a0b", "\u53cc\u4f11"] },
    { id: 1005, title: "\u8ba1\u7b97\u673a\u8bfe\u7a0b\u6559\u7814\u5458", salary: "11K-16K", company: "\u9752\u79be\u6559\u80b2\u79d1\u6280", city: "\u5317\u4eac", channel: "campus", category: "teacher", major: "education", role: "teacher", tags: ["\u6559\u7814", "\u6559\u80b2\u6280\u672f", "\u8bfe\u7a0b\u8bbe\u8ba1"] },
    { id: 1006, title: "\u94f6\u884c\u79d1\u6280\u7ba1\u57f9\u751f", salary: "16K-26K", company: "\u62db\u5546\u6570\u79d1\u94f6\u884c\u4e2d\u5fc3", city: "\u6df1\u5733", channel: "campus", category: "bank", major: "economics", role: "tech", tags: ["\u7ba1\u57f9\u751f", "\u91d1\u878d\u79d1\u6280", "\u8f6e\u5c97"] },
    { id: 1007, title: "\u91d1\u878d\u6570\u636e\u5206\u6790\u5e08", salary: "14K-22K", company: "\u62db\u5546\u6570\u79d1\u94f6\u884c\u4e2d\u5fc3", city: "\u6df1\u5733", channel: "campus", category: "bank", major: "data", role: "data", tags: ["SQL", "\u98ce\u63a7", "\u94f6\u884c"] },
    { id: 1008, title: "\u652f\u4ed8\u7cfb\u7edf\u5f00\u53d1\u5de5\u7a0b\u5e08", salary: "15K-24K", company: "\u62db\u5546\u6570\u79d1\u94f6\u884c\u4e2d\u5fc3", city: "\u6df1\u5733", channel: "social", category: "bank", major: "software", role: "tech", tags: ["\u652f\u4ed8", "\u6e05\u7ed3\u7b97", "\u63a5\u53e3\u8054\u8c03"] },
    { id: 1009, title: "\u56fd\u4f01\u4fe1\u606f\u5316\u5de5\u7a0b\u5e08", salary: "9K-15K", company: "\u4e2d\u79d1\u653f\u4f01\u4e91", city: "\u897f\u5b89", channel: "campus", category: "state", major: "software", role: "tech", tags: ["\u56fd\u4f01", "\u95e8\u6237\u7cfb\u7edf", "\u5ba1\u6279\u6d41"] },
    { id: 1010, title: "\u7f51\u7edc\u5b89\u5168\u8fd0\u7ef4\u5de5\u7a0b\u5e08", salary: "10K-16K", company: "\u4e2d\u79d1\u653f\u4f01\u4e91", city: "\u897f\u5b89", channel: "social", category: "state", major: "communication", role: "security", tags: ["\u5b89\u5168\u8fd0\u7ef4", "\u65e5\u5fd7", "\u57fa\u7ebf"] },
    { id: 1011, title: "\u6d77\u5916\u6280\u672f\u652f\u6301\u5de5\u7a0b\u5e08", salary: "13K-22K", company: "\u6d77\u84dd\u5916\u4f01\u670d\u52a1", city: "\u4e0a\u6d77", channel: "campus", category: "foreign", major: "communication", role: "support", tags: ["\u5916\u4f01", "\u82f1\u8bed", "\u6280\u672f\u652f\u6301"] },
    { id: 1012, title: "\u8de8\u5883\u9879\u76ee\u5b9e\u65bd\u987e\u95ee", salary: "12K-20K", company: "\u6d77\u84dd\u5916\u4f01\u670d\u52a1", city: "\u4e0a\u6d77", channel: "campus", category: "foreign", major: "management", role: "support", tags: ["\u5b9e\u65bd", "\u5916\u4f01", "\u5ba2\u6237\u57f9\u8bad"] },
    { id: 1013, title: "\u6570\u636e\u5206\u6790\u5e08", salary: "11K-18K", company: "\u4e91\u542f\u6570\u636e", city: "\u676d\u5dde", channel: "campus", category: "all", major: "data", role: "data", tags: ["SQL", "BI", "\u53ef\u89c6\u5316"] },
    { id: 1014, title: "\u7b97\u6cd5\u5de5\u7a0b\u5e08\u52a9\u7406", salary: "13K-22K", company: "\u4e91\u542f\u6570\u636e", city: "\u676d\u5dde", channel: "campus", category: "trainee", major: "ai", role: "ai", tags: ["AI", "Python", "\u7b97\u6cd5\u52a9\u7406"] },
    { id: 1015, title: "\u6570\u636e\u5f00\u53d1\u5de5\u7a0b\u5e08", salary: "13K-21K", company: "\u4e91\u542f\u6570\u636e", city: "\u676d\u5dde", channel: "social", category: "all", major: "data", role: "data", tags: ["\u6570\u636e\u4ed3\u5e93", "\u8c03\u5ea6", "SQL"] },
    { id: 1016, title: "\u4ea7\u54c1\u8fd0\u8425\u4e13\u5458", salary: "7K-12K", company: "\u6668\u821f\u7535\u5546", city: "\u5e7f\u5dde", channel: "campus", category: "all", major: "management", role: "product", tags: ["\u8fd0\u8425", "\u589e\u957f", "\u6570\u636e\u590d\u76d8"] },
    { id: 1017, title: "UI\u8bbe\u8ba1\u5b9e\u4e60\u751f", salary: "150-220/\u5929", company: "\u6668\u821f\u7535\u5546", city: "\u5e7f\u5dde", channel: "intern", category: "all", major: "design", role: "design", tags: ["\u5b9e\u4e60", "Figma", "\u89c6\u89c9\u8bbe\u8ba1"] },
    { id: 1018, title: "\u9879\u76ee\u52a9\u7406", salary: "6K-9K", company: "\u51cc\u5cb3\u4fe1\u606f\u7cfb\u7edf", city: "\u6210\u90fd", channel: "parttime", category: "trainee", major: "management", role: "pm", tags: ["\u9879\u76ee\u7ba1\u7406", "\u6587\u6863", "\u4ea4\u4ed8"] }
  ];

  var companies = [
    { name: "\u661f\u6f9c\u4e91\u79d1", mark: "S", color: "blue", city: "beijing", scale: "100-499\u4eba", industry: "\u4e92\u8054\u7f51/\u8f6f\u4ef6", url: "CompanyViewServlet?id=101", welfare: "\u5f39\u6027\u5de5\u4f5c\u3001\u9879\u76ee\u5956\u91d1\u3001\u6280\u672f\u5206\u4eab\u3001\u8282\u65e5\u798f\u5229\u3002" },
    { name: "\u9752\u79be\u6559\u80b2\u79d1\u6280", mark: "Q", color: "green", city: "beijing", scale: "50-99\u4eba", industry: "\u6559\u80b2\u79d1\u6280", url: "CompanyViewServlet?id=102", welfare: "\u53cc\u4f11\u3001\u6559\u7814\u57f9\u8bad\u3001\u8bfe\u7a0b\u5956\u91d1\u3001\u5047\u671f\u7a33\u5b9a\u3002" },
    { name: "\u62db\u5546\u6570\u79d1\u94f6\u884c\u4e2d\u5fc3", mark: "B", color: "red", city: "shenzhen", scale: "1000\u4eba\u4ee5\u4e0a", industry: "\u94f6\u884c/\u91d1\u878d\u79d1\u6280", url: "CompanyViewServlet?id=103", welfare: "\u516d\u9669\u4e00\u91d1\u3001\u8f6e\u5c97\u57f9\u517b\u3001\u5e74\u7ec8\u5956\u3001\u664b\u5347\u901a\u9053\u6e05\u6670\u3002" },
    { name: "\u4e2d\u79d1\u653f\u4f01\u4e91", mark: "G", color: "orange", city: "xian", scale: "500-999\u4eba", industry: "\u56fd\u4f01/\u4fe1\u606f\u5316", url: "CompanyViewServlet?id=104", welfare: "\u7a33\u5b9a\u9879\u76ee\u3001\u89c4\u8303\u7ba1\u7406\u3001\u8bc1\u4e66\u8865\u8d34\u3001\u5e26\u85aa\u5e74\u5047\u3002" },
    { name: "\u6d77\u84dd\u5916\u4f01\u670d\u52a1", mark: "F", color: "blue", city: "shanghai", scale: "500-999\u4eba", industry: "\u5916\u4f01/\u4f01\u4e1a\u670d\u52a1", url: "CompanyViewServlet?id=105", welfare: "\u82f1\u6587\u5de5\u4f5c\u73af\u5883\u3001\u6d77\u5916\u9879\u76ee\u3001\u5546\u4e1a\u4fdd\u9669\u3001\u8865\u5145\u5e74\u5047\u3002" },
    { name: "\u4e91\u542f\u6570\u636e", mark: "D", color: "orange", city: "hangzhou", scale: "100-499\u4eba", industry: "\u5927\u6570\u636e/\u4eba\u5de5\u667a\u80fd", url: "CompanyViewServlet?id=106", welfare: "\u6280\u672f\u6c1b\u56f4\u6d53\u3001\u5bfc\u5e08\u5236\u3001\u6570\u636e\u5b9e\u9a8c\u73af\u5883\u3001\u5b66\u4e60\u8865\u8d34\u3002" }
  ];

  var roleOptions = [
    ["tech", "\u6280\u672f\u7814\u53d1"], ["product", "\u4ea7\u54c1\u8fd0\u8425"], ["data", "\u6570\u636e\u5206\u6790"],
    ["support", "\u5b9e\u65bd\u8fd0\u7ef4"], ["design", "\u8bbe\u8ba1\u4f53\u9a8c"], ["teacher", "\u6559\u80b2\u57f9\u8bad"],
    ["bank", "\u91d1\u878d\u79d1\u6280"], ["ai", "\u7b97\u6cd5AI"], ["test", "\u6d4b\u8bd5\u8d28\u91cf"],
    ["pm", "\u9879\u76ee\u7ba1\u7406"], ["security", "\u7f51\u7edc\u5b89\u5168"]
  ];

  var majorOptions = [
    ["computer", "\u8ba1\u7b97\u673a"], ["software", "\u8f6f\u4ef6"], ["education", "\u6559\u80b2\u5b66"],
    ["ai", "\u4eba\u5de5\u667a\u80fd"], ["electronics", "\u7535\u5b50\u4fe1\u606f"], ["data", "\u6570\u636e\u79d1\u5b66"],
    ["management", "\u7ba1\u7406\u5b66"], ["economics", "\u7ecf\u6d4e\u5b66"], ["design", "\u8bbe\u8ba1\u5b66"],
    ["math", "\u6570\u5b66"], ["communication", "\u901a\u4fe1\u5de5\u7a0b"], ["automation", "\u81ea\u52a8\u5316"]
  ];

  var categoryToFilter = {
    trainee: { mode: "role", value: "ai" },
    teacher: { mode: "role", value: "teacher" },
    bank: { mode: "role", value: "bank" },
    state: { mode: "role", value: "tech" },
    foreign: { mode: "role", value: "support" }
  };

  var filterToCategory = {
    teacher: "teacher",
    bank: "bank",
    ai: "trainee",
    education: "teacher",
    economics: "bank"
  };

  var state = { channel: "campus", category: "all", filterMode: "major", filterValue: "education", searchType: "all", keyword: "" };

  function $(selector) { return document.querySelector(selector); }
  function $all(selector) { return Array.prototype.slice.call(document.querySelectorAll(selector)); }
  function setActive(buttons, active) { buttons.forEach(function (button) { button.classList.toggle("active", button === active); }); }
  function escapeHtml(value) {
    return String(value || "").replace(/[&<>"']/g, function (char) {
      return ({ "&": "&amp;", "<": "&lt;", ">": "&gt;", '"': "&quot;", "'": "&#39;" })[char];
    });
  }
  function jobMatches(job) {
    var keyword = state.keyword.trim().toLowerCase();
    var haystack = [job.title, job.company, job.city, job.tags.join(" ")].join(" ").toLowerCase();
    var typeOk = state.searchType === "all" || job.role === state.searchType || job.category === state.searchType;
    var channelOk = !state.channel || job.channel === state.channel;
    var categoryOk = state.category === "all" || job.category === state.category;
    var filterOk = !state.filterValue || job.major === state.filterValue || job.role === state.filterValue || job.category === state.filterValue;
    var keywordOk = !keyword || haystack.indexOf(keyword) >= 0;
    return typeOk && channelOk && categoryOk && filterOk && keywordOk;
  }
  function renderJobs() {
    var grid = $("#interactiveJobGrid");
    if (!grid) return;
    var filtered = jobs.filter(jobMatches);
    $("#jobResultMeta").textContent = filtered.length ? "\u5df2\u4e3a\u4f60\u7b5b\u9009\u51fa " + filtered.length + " \u4e2a\u5339\u914d\u804c\u4f4d" : "\u6ca1\u6709\u627e\u5230\u5339\u914d\u804c\u4f4d\uff0c\u53ef\u5207\u6362\u7b5b\u9009\u6761\u4ef6";
    if (!filtered.length) {
      grid.innerHTML = '<article class="campus-job-card"><div class="campus-job-link"><div class="job-title-row"><h3>\u6ca1\u6709\u627e\u5230\u5339\u914d\u7684\u804c\u4f4d</h3><strong>--</strong></div><div class="job-tags"><span>\u6362\u4e00\u4e2a\u5173\u952e\u8bcd</span><span>\u6216\u5207\u6362\u7b5b\u9009\u6761\u4ef6</span></div><div class="job-company-row"><span class="company-mark">IT</span><span class="company-text">ITOffer</span></div></div></article>';
      return;
    }
    grid.innerHTML = filtered.map(function (job) {
      return '<article class="campus-job-card">'
        + '<a class="campus-job-link job-open" href="JobServlet?type=select&jobid=' + encodeURIComponent(job.id) + '" data-job-title="' + escapeHtml(job.title) + '">'
        + '<div class="job-title-row"><h3>' + escapeHtml(job.title) + '</h3><strong>' + escapeHtml(job.salary) + '</strong></div>'
        + '<div class="job-tags">' + job.tags.map(function (tag) { return '<span>' + escapeHtml(tag) + '</span>'; }).join("") + '</div>'
        + '<div class="job-company-row"><span class="company-mark">IT</span><span class="company-text">' + escapeHtml(job.company) + '</span><em>' + escapeHtml(job.city) + '</em></div>'
        + '</a></article>';
    }).join("");
  }
  function renderCompanies(city) {
    var grid = $("#interactiveCompanyGrid");
    if (!grid) return;
    var filtered = city === "all" ? companies : companies.filter(function (company) { return company.city === city; });
    grid.innerHTML = filtered.map(function (company) {
      return '<article class="hot-company-card">'
        + '<a class="company-card-head company-home-link" href="' + company.url + '"><span class="logo ' + company.color + '">' + company.mark + '</span><div><h3>' + escapeHtml(company.name) + '</h3><p><span>\u6f14\u793a\u4f01\u4e1a</span><span>' + company.scale + '</span><span>' + company.industry + '</span></p></div><em>\u8be6\u60c5</em></a>'
        + '<p class="welfare">' + escapeHtml(company.welfare) + '</p>'
        + '<div class="company-actions"><button type="button" data-company-action="campus" data-company-name="' + escapeHtml(company.name) + '">\u6821\u62db\u804c\u4f4d</button><button type="button" data-company-action="intern" data-company-name="' + escapeHtml(company.name) + '">\u5b9e\u4e60\u804c\u4f4d</button><button type="button" data-company-action="review" data-company-name="' + escapeHtml(company.name) + '">\u516c\u53f8\u8bc4\u4ef7</button></div>'
        + '</article>';
    }).join("");
  }
  function renderFilterOptions() {
    var options = state.filterMode === "role" ? roleOptions : majorOptions;
    $("#filterOptionGrid").innerHTML = options.map(function (item) {
      var activeClass = item[0] === state.filterValue ? ' class="active"' : "";
      return '<button type="button" data-filter-value="' + item[0] + '"' + activeClass + '>' + item[1] + '</button>';
    }).join("");
  }

  function syncFilterModeButtons() {
    $all("[data-filter-mode]").forEach(function (button) {
      button.classList.toggle("active", button.getAttribute("data-filter-mode") === state.filterMode);
    });
  }

  function syncCategoryTabs() {
    $all("[data-job-category]").forEach(function (button) {
      button.classList.toggle("active", button.getAttribute("data-job-category") === state.category);
    });
  }

  function setFilter(mode, value) {
    state.filterMode = mode;
    state.filterValue = value || "";
    syncFilterModeButtons();
    renderFilterOptions();
  }
  function showCompanyAction(name, action) {
    var output = $("#companyActionOutput");
    if (!output) return;
    output.hidden = false;
    if (action === "review") {
      output.innerHTML = '<h3>' + escapeHtml(name) + ' \u516c\u53f8\u8bc4\u4ef7</h3><p>\u7efc\u5408\u8bc4\u5206 4.7 / 5\uff0c\u9002\u5408\u6f14\u793a\u516c\u53f8\u4fe1\u606f\u548c\u804c\u4f4d\u8054\u52a8\u3002</p>';
      return;
    }
    state.channel = action === "intern" ? "intern" : "campus";
    state.keyword = name;
    $("#bossSearchForm input[name='keyword']").value = name;
    renderJobs();
    output.innerHTML = '<h3>' + escapeHtml(name) + ' ' + (action === "intern" ? "\u5b9e\u4e60\u804c\u4f4d" : "\u6821\u62db\u804c\u4f4d") + '</h3><p>\u5df2\u5728\u70ed\u95e8\u6821\u62db\u533a\u57df\u7b5b\u9009\u8be5\u516c\u53f8\u7684\u76f8\u5173\u804c\u4f4d\u3002</p>';
  }
  function bind() {
    $all("[data-job-channel]").forEach(function (button) {
      button.addEventListener("click", function () {
        setActive($all("[data-job-channel]"), button);
        state.channel = button.getAttribute("data-job-channel");
        renderJobs();
      });
    });
    $all("[data-job-category]").forEach(function (button) {
      button.addEventListener("click", function () {
        state.category = button.getAttribute("data-job-category");
        syncCategoryTabs();
        if (categoryToFilter[state.category]) {
          setFilter(categoryToFilter[state.category].mode, categoryToFilter[state.category].value);
        }
        renderJobs();
      });
    });
    $all("[data-filter-mode]").forEach(function (button) {
      button.addEventListener("click", function () {
        state.filterMode = button.getAttribute("data-filter-mode");
        state.filterValue = "";
        syncFilterModeButtons();
        renderFilterOptions();
        renderJobs();
      });
    });
    $("#filterOptionGrid").addEventListener("click", function (event) {
      var button = event.target.closest("[data-filter-value]");
      if (!button) return;
      setActive($all("#filterOptionGrid [data-filter-value]"), button);
      state.filterValue = button.getAttribute("data-filter-value");
      state.category = filterToCategory[state.filterValue] || "all";
      syncCategoryTabs();
      renderJobs();
    });
    $("#searchTypeButton").addEventListener("click", function () { $("#searchTypeMenu").classList.toggle("open"); });
    $("#searchTypeMenu").addEventListener("click", function (event) {
      var button = event.target.closest("[data-search-type]");
      if (!button) return;
      state.searchType = button.getAttribute("data-search-type");
      $("#searchTypeButton").textContent = button.textContent;
      $("#searchTypeMenu").classList.remove("open");
      renderJobs();
    });
    $("#bossSearchForm").addEventListener("submit", function (event) {
      event.preventDefault();
      state.keyword = $("#bossSearchForm input[name='keyword']").value;
      renderJobs();
    });
    $all("[data-promo]").forEach(function (button) {
      button.addEventListener("click", function () {
        var promo = button.getAttribute("data-promo");
        state.keyword = promo === "java" ? "Java" : "";
        state.filterValue = promo === "data" ? "data" : promo === "product" ? "product" : "";
        state.category = filterToCategory[state.filterValue] || "all";
        syncCategoryTabs();
        renderFilterOptions();
        $("#bossSearchForm input[name='keyword']").value = state.keyword;
        renderJobs();
      });
    });
    $all("[data-company-city]").forEach(function (button) {
      button.addEventListener("click", function () {
        setActive($all("[data-company-city]"), button);
        renderCompanies(button.getAttribute("data-company-city"));
      });
    });
    document.addEventListener("click", function (event) {
      var actionButton = event.target.closest("[data-company-action]");
      if (actionButton) {
        showCompanyAction(actionButton.getAttribute("data-company-name"), actionButton.getAttribute("data-company-action"));
      }
    });
  }
  document.addEventListener("DOMContentLoaded", function () {
    if (!$("#interactiveJobGrid")) return;
    bind();
    syncFilterModeButtons();
    syncCategoryTabs();
    renderFilterOptions();
    renderJobs();
    renderCompanies("beijing");
  });
})();
