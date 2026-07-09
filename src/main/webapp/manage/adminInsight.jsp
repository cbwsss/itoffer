<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
  <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
  <title>智能工作台</title>
  <link href="../css/manageadmin.css" rel="stylesheet" type="text/css" />
  <style>
    body { background:#f5f8fa; min-width:980px; }
    .insight-wrap { padding:12px; }
    .insight-head { height:40px; line-height:40px; margin-bottom:12px; }
    .insight-head h2 { float:left; font-size:18px; font-weight:bold; color:#056dae; }
    .insight-head p { float:left; margin-left:18px; color:#687f92; }
    .insight-head button { float:right; width:96px; height:32px; margin-top:4px; background:#2d8cf0; color:#fff; border-radius:3px; cursor:pointer; }
    .metric-grid { display:grid; grid-template-columns:repeat(4, 1fr); gap:12px; margin-bottom:12px; }
    .metric-card { background:#fff; border:1px solid #d7e4ea; padding:16px; min-height:70px; }
    .metric-card strong { display:block; font-size:26px; color:#0b79b7; line-height:32px; }
    .metric-card span { color:#687f92; }
    .action-grid { display:grid; grid-template-columns:repeat(3, 1fr); gap:12px; margin-bottom:12px; }
    .action-card { display:block; background:#fff; border:1px solid #d7e4ea; padding:14px; min-height:86px; color:#000; }
    .action-card strong { display:block; color:#056dae; font-size:14px; margin-bottom:8px; }
    .action-card span { color:#687f92; line-height:20px; }
    .insight-grid { display:grid; grid-template-columns:1fr 1fr; gap:12px; }
    .insight-box { background:#fff; border:1px solid #d7e4ea; padding:12px; min-height:210px; }
    .insight-box h3 { font-size:14px; font-weight:bold; color:#056dae; margin-bottom:10px; }
    .insight-list li { height:34px; line-height:34px; border-bottom:1px dotted #c7c7c7; overflow:hidden; }
    .insight-list b { float:left; width:52px; color:#ea2020; }
    .insight-list span { float:left; max-width:70%; white-space:nowrap; overflow:hidden; text-overflow:ellipsis; }
    .insight-list em { float:right; color:#687f92; font-style:normal; }
    .status-text { color:#687f92; line-height:26px; }
  </style>
</head>
<body>
<div class="place">
  <span>位置：</span>
  <ul class="placeul">
    <li>后台管理</li>
    <li>智能工作台</li>
  </ul>
</div>

<div class="insight-wrap">
  <div class="insight-head">
    <h2 id="workspaceTitle">智能工作台</h2>
    <p id="scopeInfo">正在读取登录者范围...</p>
    <button type="button" id="refreshInsight">刷新</button>
  </div>

  <div class="metric-grid" id="metricGrid">
    <div class="metric-card"><strong>0</strong><span>职位数</span></div>
    <div class="metric-card"><strong>0</strong><span>简历数</span></div>
    <div class="metric-card"><strong>0</strong><span>投递数</span></div>
    <div class="metric-card"><strong>0</strong><span>企业数</span></div>
  </div>

  <div class="action-grid" id="quickActions"></div>

  <div class="insight-grid" id="panelGrid"></div>
</div>

<script>
(function () {
  var roleConfig = {
    3: {
      title: "系统管理员工作台",
      metrics: ["平台职位", "平台简历", "总投递", "企业总数"],
      panels: [
        { id:"alertList", title:"平台治理提醒", type:"alerts" },
        { id:"focusList", title:"地区职位分布", type:"focus" },
        { id:"hotJobList", title:"平台热门岗位", type:"hotJobs" },
        { id:"salaryList", title:"薪资结构参考", type:"salary" }
      ]
    },
    2: {
      title: "企业招聘工作台",
      metrics: ["本企业职位", "相关简历", "本企业投递", "绑定企业"],
      panels: [
        { id:"alertList", title:"招聘处理提醒", type:"alerts" },
        { id:"candidateList", title:"高匹配候选人", type:"candidates" },
        { id:"hotJobList", title:"本企业岗位热度", type:"hotJobs" },
        { id:"salaryList", title:"本企业薪资竞争力", type:"salary" }
      ]
    },
    1: {
      title: "简历运营工作台",
      metrics: ["平台职位", "简历总数", "总投递", "企业总数"],
      panels: [
        { id:"alertList", title:"简历服务提醒", type:"alerts" },
        { id:"focusList", title:"简历完整度分布", type:"focus" },
        { id:"hotJobList", title:"求职热门方向", type:"hotJobs" },
        { id:"salaryList", title:"岗位薪资参考", type:"salary" }
      ]
    }
  };

  var alertNames = {
    platformJobs: "平台职位数",
    platformCompanies: "企业库规模",
    platformApplications: "平台投递量",
    pendingApplications: "待审核投递",
    reviewedApplications: "已审核投递",
    notifiedApplications: "已通知投递",
    highMatchCandidates: "高匹配候选人",
    lowCompletenessResumes: "待完善简历",
    allResumes: "简历总量",
    hotJobs: "高热度岗位",
    highSalaryJobs: "高薪岗位",
    applications: "总投递量"
  };

  function text(value) {
    return value == null ? "" : String(value);
  }

  function configFor(roleCode) {
    return roleConfig[roleCode] || roleConfig[1];
  }

  function setMetrics(stats, labels) {
    var cards = document.querySelectorAll("#metricGrid .metric-card");
    var values = [stats.jobCount || 0, stats.resumeCount || 0, stats.applicationCount || 0, stats.companyCount || 0];
    for (var i = 0; i < cards.length; i++) {
      cards[i].querySelector("strong").textContent = values[i];
      cards[i].querySelector("span").textContent = labels[i];
    }
  }

  function renderActions(actions) {
    var box = document.getElementById("quickActions");
    box.innerHTML = "";
    if (!actions || !actions.length) {
      return;
    }
    actions.forEach(function (item) {
      var a = document.createElement("a");
      a.className = "action-card";
      a.href = item.url || "#";
      a.onclick = function () {
        if (parent && parent.leftFrame && parent.leftFrame.activateMenuByHref) {
          parent.leftFrame.activateMenuByHref(item.url || "");
        }
      };
      a.innerHTML = "<strong>" + text(item.title) + "</strong><span>" + text(item.description) + "</span>";
      box.appendChild(a);
    });
  }

  function renderPanelShell(config) {
    var grid = document.getElementById("panelGrid");
    grid.innerHTML = "";
    config.panels.forEach(function (panel) {
      var article = document.createElement("div");
      article.className = "insight-box";
      article.innerHTML = "<h3>" + panel.title + "</h3><ul class=\"insight-list\" id=\"" + panel.id + "\"></ul>";
      grid.appendChild(article);
    });
  }

  function renderList(id, items, mapItem) {
    var list = document.getElementById(id);
    if (!list) {
      return;
    }
    list.innerHTML = "";
    if (!items || !items.length) {
      list.innerHTML = "<li class=\"status-text\">暂无数据</li>";
      return;
    }
    items.forEach(function (item) {
      var data = mapItem(item);
      var li = document.createElement("li");
      li.innerHTML = "<b>" + text(data.value) + "</b><span>" + text(data.name) + "</span><em>" + text(data.extra) + "</em>";
      list.appendChild(li);
    });
  }

  function renderTypedPanels(report, config) {
    config.panels.forEach(function (panel) {
      if (panel.type === "alerts") {
        renderList(panel.id, report.alerts, function (item) {
          return { value:item.value, name:alertNames[item.name] || item.name, extra:"" };
        });
      } else if (panel.type === "focus") {
        renderList(panel.id, report.focusItems, function (item) {
          return { value:item.value, name:item.name, extra:"" };
        });
      } else if (panel.type === "hotJobs") {
        renderList(panel.id, report.hotJobs, function (item) {
          return { value:item.heatScore, name:item.job && item.job.jobName, extra:item.competitionLevel };
        });
      } else if (panel.type === "salary") {
        renderList(panel.id, report.highSalaryJobs, function (item) {
          return { value:item.monthlySalary, name:item.job && item.job.jobName, extra:item.salaryLevel };
        });
      } else if (panel.type === "candidates") {
        renderList(panel.id, report.topCandidates, function (item) {
          return {
            value:item.match ? item.match.score : 0,
            name:item.resume ? item.resume.realName : "",
            extra:item.job ? item.job.jobName : ""
          };
        });
      }
    });
  }

  function loadReport() {
    fetch("../innovation?action=adminInsights&limit=8&cacheSeconds=60")
      .then(function (response) { return response.json(); })
      .then(function (report) {
        if (!report.stats) {
          throw new Error(report.name === "error" ? "接口未识别或服务未重启" : "接口返回结构不正确");
        }
        var config = configFor(report.roleCode);
        document.getElementById("workspaceTitle").textContent = config.title;
        document.getElementById("scopeInfo").textContent = (report.roleName || "") + " / " + (report.scopeName || "");
        setMetrics(report.stats || {}, config.metrics);
        renderActions(report.quickActions);
        renderPanelShell(config);
        renderTypedPanels(report, config);
      })
      .catch(function () {
        setMetrics({}, roleConfig[1].metrics);
        document.getElementById("scopeInfo").textContent = "数据读取失败，请重启服务或检查数据库";
        renderPanelShell(roleConfig[1]);
        renderList("alertList", [{ name:"读取失败", value:0 }], function (item) {
          return { value:item.value, name:item.name, extra:"" };
        });
      });
  }

  document.getElementById("refreshInsight").onclick = loadReport;
  loadReport();
})();
</script>
</body>
</html>
