(function () {
  var jobs = [
    { id: 1, title: "Java开发工程师", salary: "25-35K·15薪", company: "BOSS直聘", city: "北京", channel: "campus", category: "all", major: "computer", role: "tech", tags: ["校招", "本科", "后端开发"] },
    { id: 2, title: "AI数据标注项目经理", salary: "25-50K·15薪", company: "腾讯", city: "北京", channel: "campus", category: "trainee", major: "ai", role: "data", tags: ["3-5年", "本科", "AI评测"] },
    { id: 3, title: "数据分析师", salary: "15-25K", company: "阿里巴巴集团", city: "杭州", channel: "campus", category: "all", major: "data", role: "data", tags: ["校招", "SQL", "BI"] },
    { id: 4, title: "产品运营专员", salary: "12-18K", company: "网易", city: "广州", channel: "intern", category: "all", major: "management", role: "product", tags: ["实习", "内容运营", "用户增长"] },
    { id: 5, title: "软件测试工程师", salary: "14-22K", company: "京东集团", city: "北京", channel: "campus", category: "state", major: "software", role: "tech", tags: ["校招", "自动化测试", "接口测试"] },
    { id: 6, title: "信息技术教师", salary: "10-16K", company: "北京教育科技", city: "北京", channel: "social", category: "teacher", major: "education", role: "support", tags: ["教师", "计算机课程", "双休"] },
    { id: 7, title: "银行科技管培生", salary: "18-28K", company: "招商银行", city: "深圳", channel: "campus", category: "bank", major: "economics", role: "tech", tags: ["管培生", "金融科技", "轮岗"] },
    { id: 8, title: "海外技术支持工程师", salary: "16-26K", company: "华为", city: "上海", channel: "social", category: "foreign", major: "communication", role: "support", tags: ["海外", "通信工程", "英语"] },
    { id: 9, title: "前端开发实习生", salary: "180-250/天", company: "百度", city: "北京", channel: "intern", category: "all", major: "computer", role: "tech", tags: ["实习", "Vue", "React"] },
    { id: 10, title: "兼职数据清洗助理", salary: "120-180/天", company: "数据工坊", city: "全国", channel: "parttime", category: "all", major: "data", role: "data", tags: ["兼职", "远程", "Excel"] },
    { id: 11, title: "UI设计实习生", salary: "150-220/天", company: "小米", city: "北京", channel: "intern", category: "all", major: "design", role: "product", tags: ["实习", "Figma", "视觉设计"] },
    { id: 12, title: "自动化实施工程师", salary: "13-20K", company: "凌志软件", city: "上海", channel: "social", category: "all", major: "automation", role: "support", tags: ["实施", "自动化", "客户交付"] }
  ];

  var companies = [
    { name: "百度", mark: "B", color: "blue", city: "beijing", scale: "10000人以上", industry: "互联网", url: "https://www.baidu.com", welfare: "弹性工作、餐补、交通补助、节日福利、成长空间大..." },
    { name: "京东集团", mark: "J", color: "red", city: "beijing", scale: "10000人以上", industry: "电子商务", url: "https://www.jd.com", welfare: "五险一金、补充医疗、定期体检、年终奖、股票期权..." },
    { name: "阿里巴巴集团", mark: "A", color: "orange", city: "shanghai", scale: "10000人以上", industry: "互联网", url: "https://www.alibaba.com", welfare: "团队氛围好、技术成长快、员工旅游、长期激励..." },
    { name: "网易", mark: "N", color: "green", city: "guangzhou", scale: "10000人以上", industry: "互联网", url: "https://www.163.com", welfare: "五险一金、全勤奖、年终奖、带薪年假、免费班车..." },
    { name: "华为", mark: "H", color: "blue", city: "shenzhen", scale: "10000人以上", industry: "计算机软件", url: "https://www.huawei.com", welfare: "技术氛围浓、项目挑战大、培养体系完善、全球业务..." },
    { name: "小米", mark: "M", color: "orange", city: "beijing", scale: "10000人以上", industry: "智能硬件", url: "https://www.mi.com", welfare: "扁平沟通、年度体检、餐补、带薪年假、成长快..." }
  ];

  var roleOptions = [
    ["tech", "技术研发"], ["product", "产品运营"], ["data", "数据分析"],
    ["support", "实施运维"], ["design", "设计体验"], ["teacher", "教育培训"],
    ["bank", "金融科技"], ["ai", "算法AI"], ["test", "测试质量"],
    ["sales", "市场商务"], ["pm", "项目管理"], ["security", "网络安全"]
  ];

  var state = {
    channel: "campus",
    category: "all",
    filterMode: "major",
    filterValue: "",
    searchType: "all",
    keyword: ""
  };

  function $(selector) { return document.querySelector(selector); }
  function $all(selector) { return Array.prototype.slice.call(document.querySelectorAll(selector)); }

  function setActive(buttons, active) {
    buttons.forEach(function (button) { button.classList.toggle("active", button === active); });
  }

  function escapeHtml(value) {
    return String(value || "").replace(/[&<>"']/g, function (char) {
      return ({ "&": "&amp;", "<": "&lt;", ">": "&gt;", '"': "&quot;", "'": "&#39;" })[char];
    });
  }

  function jobMatches(job) {
    var keyword = state.keyword.trim().toLowerCase();
    var haystack = [job.title, job.company, job.city, job.tags.join(" ")].join(" ").toLowerCase();
    var typeOk = state.searchType === "all" || job.role === state.searchType;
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
    $("#jobResultMeta").textContent = filtered.length ? "已为你筛选出 " + filtered.length + " 个匹配职位" : "没有找到匹配职位，已展示可调整的筛选条件";
    if (!filtered.length) {
      grid.innerHTML = '<article class="campus-job-card"><div class="campus-job-link"><div class="job-title-row"><h3>没有找到匹配的职位</h3><strong>--</strong></div><div class="job-tags"><span>换一个关键词</span><span>或切换筛选条件</span></div><div class="job-company-row"><span class="company-mark">IT</span><span class="company-text">ITOffer</span></div></div></article>';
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
        + '<a class="company-card-head company-home-link" href="' + company.url + '" target="_blank" rel="noopener"><span class="logo ' + company.color + '">' + company.mark + '</span><div><h3>' + escapeHtml(company.name) + '</h3><p><span>已上市</span><span>' + company.scale + '</span><span>' + company.industry + '</span></p></div><em>主页</em></a>'
        + '<p class="welfare">' + escapeHtml(company.welfare) + '</p>'
        + '<div class="company-actions"><button type="button" data-company-action="campus" data-company-name="' + escapeHtml(company.name) + '">校招职位</button><button type="button" data-company-action="intern" data-company-name="' + escapeHtml(company.name) + '">实习职位</button><button type="button" data-company-action="review" data-company-name="' + escapeHtml(company.name) + '">公司评价</button></div>'
        + '</article>';
    }).join("");
  }

  function renderRoleOptions() {
    var grid = $("#filterOptionGrid");
    grid.innerHTML = roleOptions.map(function (item) {
      return '<button type="button" data-filter-value="' + item[0] + '">' + item[1] + '</button>';
    }).join("");
  }

  function showCompanyAction(name, action) {
    var output = $("#companyActionOutput");
    if (!output) return;
    output.hidden = false;
    if (action === "review") {
      output.innerHTML = '<h3>' + escapeHtml(name) + ' 公司评价</h3><p>综合评分 4.7 / 5。技术氛围较强，培养体系完整，适合校招和实习生积累项目经验。</p>';
      return;
    }
    state.channel = action === "intern" ? "intern" : "campus";
    state.keyword = name;
    $("#bossSearchForm input[name='keyword']").value = name;
    renderJobs();
    output.innerHTML = '<h3>' + escapeHtml(name) + ' ' + (action === "intern" ? "实习职位" : "校招职位") + '</h3><p>已在热门校招区域筛选该公司的相关职位。</p>';
  }

  function bind() {
    $all("[data-job-channel]").forEach(function (button) {
      button.addEventListener("click", function () {
        setActive($all("[data-job-channel]"), button);
        state.channel = button.getAttribute("data-job-channel");
        state.category = "all";
        $all("[data-job-category]").forEach(function (tab) { tab.classList.toggle("active", tab.getAttribute("data-job-category") === "all"); });
        renderJobs();
      });
    });

    $all("[data-job-category]").forEach(function (button) {
      button.addEventListener("click", function () {
        setActive($all("[data-job-category]"), button);
        state.category = button.getAttribute("data-job-category");
        renderJobs();
      });
    });

    $all("[data-filter-mode]").forEach(function (button) {
      button.addEventListener("click", function () {
        setActive($all("[data-filter-mode]"), button);
        state.filterMode = button.getAttribute("data-filter-mode");
        state.filterValue = "";
        if (state.filterMode === "role") renderRoleOptions();
        renderJobs();
      });
    });

    $("#filterOptionGrid").addEventListener("click", function (event) {
      var button = event.target.closest("[data-filter-value]");
      if (!button) return;
      setActive($all("#filterOptionGrid [data-filter-value]"), button);
      state.filterValue = button.getAttribute("data-filter-value");
      renderJobs();
    });

    $("#searchTypeButton").addEventListener("click", function () {
      $("#searchTypeMenu").classList.toggle("open");
    });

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
        return;
      }
    });
  }

  document.addEventListener("DOMContentLoaded", function () {
    if (!$("#interactiveJobGrid")) return;
    bind();
    renderJobs();
    renderCompanies("beijing");
  });
})();
