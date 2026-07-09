<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%
String basePath = request.getScheme() + "://" + request.getServerName() + ":"
        + request.getServerPort() + request.getContextPath() + "/";
%>
<!doctype html>
<html>
<head>
<meta charset="utf-8">
<title>职位申请查询列表</title>
<base href="<%=basePath%>"/>
<link href="css/manageadmin.css" rel="stylesheet" type="text/css" />
<style type="text/css">
.muted-action { color:#888; }
.role-tip { color:#687f92; line-height:32px; margin-left:12px; }
.locked-select { background:#eef5f8; color:#687f92; }
</style>
<script src="js/Calendar6.js" type="text/javascript"></script>
<script type="text/javascript" src="js/jquery-2.1.3.min.js"></script>
<script type="text/javascript">
var currentPageNo = 1;
var currentUserRole = ${sessionScope.SESSION_USER.userRole};
var currentUserCompanyId = ${sessionScope.SESSION_USER.userCompanyId};
var canOperateApplication = currentUserRole === 2 && currentUserCompanyId > 0;

$(function() {
    loadCompanyData();
    query(1);
    renderRoleTip();
});

function renderRoleTip() {
    var tip = "系统管理员可查看全平台投递，通知发送仅企业管理员可用。";
    if (canOperateApplication) {
        tip = "当前企业管理员只处理绑定企业的投递和通知。";
    }
    $("#roleTip").text(tip);
}

function loadCompanyData() {
    $.getJSON("JobApplyServlet", {"type": "companyNameList"}, function(list) {
        var companySelect = $("#companyId");
        for (var i = 0; i < list.length; i++) {
            companySelect.append(new Option(list[i].companyName, list[i].companyId));
        }
        if (currentUserRole === 2 && currentUserCompanyId > 0) {
            companySelect.val(String(currentUserCompanyId));
            companySelect.prop("disabled", true).addClass("locked-select");
        }
        queryJob(document.getElementById("companyId"));
    });
}

function queryJob(companyElem) {
    var companyId = companyElem.value;
    var jobSelect = document.getElementById("jobId");
    jobSelect.options.length = 1;
    $.getJSON("JobApplyServlet", {"type": "jobNameList", "companyId": companyId}, function(json) {
        for (var i = 0; i < json.length; i++) {
            jobSelect.options.add(new Option(json[i].jobName, json[i].jobId));
        }
    });
}

function query(pageNo) {
    currentPageNo = pageNo || 1;
    $.getJSON("JobApplyServlet", {
        "type": "query",
        "companyId": $("#companyId").val(),
        "jobId": $("#jobId").val(),
        "startDate": $("#startDate").val(),
        "endDate": $("#endDate").val(),
        "pageNo": currentPageNo
    }, function(pageBean) {
        renderTable(pageBean.pageData || []);
        renderPagination(pageBean);
    }).fail(function(xhr) {
        var message = "无权查看投递数据";
        if (xhr.responseJSON && xhr.responseJSON.message) {
            message = xhr.responseJSON.message;
        }
        $("#viewData").html("<tr height='50px'><td colspan='5'>" + htmlEscape(message) + "</td></tr>");
        $("#pagination").html("");
    });
}

function renderTable(list) {
    var html = "";
    if (list.length == 0) {
        html = "<tr height='50px'><td colspan='5'>没有匹配查询的数据</td></tr>";
    }
    for (var i = 0; i < list.length; i++) {
        html += "<tr height='50px'>";
        html += "<td>" + htmlEscape(list[i].applicant.resume.realName) + "</td>";
        html += "<td>" + htmlEscape(list[i].job.jobName) + "</td>";
        html += "<td>" + getApplyStateName(list[i].applyState) + "</td>";
        html += "<td>" + formatDate(list[i].applyDate) + "</td>";
        html += "<td>" + renderApplyActions(list[i]) + "</td>";
        html += "</tr>";
    }
    $("#viewData").html(html);
}

function renderPagination(pageBean) {
    var totalPages = pageBean.totalPages || 0;
    var pageNo = pageBean.pageNo || 1;
    var html = "<div class='message'>共 <i class='blue'>" + totalPages + "</i> 页，"
            + "当前第&nbsp;<i class='blue'>" + pageNo + "&nbsp;</i>页，"
            + "共 <i class='blue'>" + (pageBean.recordCount || 0) + "</i> 条</div>";
    html += "<ul class='paginList'>";
    html += "<li class='paginItem'><a href='javascript:query(1)'>首页</a></li>";
    if (pageBean.hasPreviousPage) {
        html += "<li class='paginItem'><a href='javascript:query(" + (pageNo - 1)
                + ")'>上一页<span class='pagepre'></span></a></li>";
    }
    if (pageBean.hasNextPage) {
        html += "<li class='paginItem'><a href='javascript:query(" + (pageNo + 1)
                + ")'>下一页<span class='pagenxt'></span></a></li>";
    }
    html += "<li class='paginItem'><a href='javascript:query(" + (totalPages == 0 ? 1 : totalPages)
            + ")'>尾页</a></li>";
    html += "</ul>";
    $("#pagination").html(html);
}

function getApplyStateName(state) {
    if (state == 1) return "已申请";
    if (state == 2) return "已审核";
    if (state == 3) return "已通知";
    return "未知";
}

function formatDate(value) {
    if (!value) return "";
    return new Date(value).toLocaleString();
}

function htmlEscape(value) {
    if (value == null) return "";
    return String(value)
            .replace(/&/g, "&amp;")
            .replace(/</g, "&lt;")
            .replace(/>/g, "&gt;")
            .replace(/"/g, "&quot;")
            .replace(/'/g, "&#39;");
}

function renderApplyActions(apply) {
    if (!canOperateApplication) {
        return "<span class='muted-action'>仅企业管理员可操作</span>";
    }
    var html = "";
    if (apply.applyState == 1) {
        html += "<a href='javascript:void(0)' class='tablelink' onclick='updateApplyState("
                + apply.applyId + ", 2)'>申请审核</a>";
    } else {
        html += "<span class='muted-action'>已审核</span>";
    }
    html += " &nbsp;&nbsp;";
    if (apply.applyState == 3) {
        html += "<span class='muted-action'>已通知</span>";
    } else {
        html += "<a href='javascript:void(0)' class='tablelink' onclick='updateApplyState("
                + apply.applyId + ", 3)'>面试通知</a>";
    }
    return html;
}

function updateApplyState(applyId, applyState) {
    if (!canOperateApplication) {
        alert("只有绑定企业的企业管理员才能审核或发送通知");
        return;
    }
    var message = applyState == 2 ? "确认审核该申请？" : "确认发送面试通知？";
    if (!confirm(message)) {
        return;
    }
    $.ajax({
        url: "JobApplyServlet",
        type: "post",
        dataType: "json",
        data: {
            "type": "updateState",
            "applyId": applyId,
            "applyState": applyState
        },
        success: function(result) {
            if (result && result.success) {
                query(currentPageNo);
                return;
            }
            alert(result && result.message ? result.message : "操作失败");
        },
        error: function(xhr) {
            var message = "操作失败，请稍后重试";
            if (xhr.responseJSON && xhr.responseJSON.message) {
                message = xhr.responseJSON.message;
            }
            alert(message);
        }
    });
}
</script>
</head>
<body>
<div class="place"><span>位置：</span>
  <ul class="placeul">
    <li><a href="manage/adminInsight.jsp">后台首页</a></li>
    <li>职位申请查询列表</li>
  </ul>
</div>
<div class="rightinfo">
  <div class="tools">
  <ul class="seachform">
      <li>
        <div class="vocation">
          所属企业：<select class="select3" name="companyId" id="companyId" onchange="queryJob(this)">
            <option value="0">全部企业</option>
          </select>
        </div>
      </li>
      <li>
        <div class="vocation">
          所属职位：<select class="select3" name="jobId" id="jobId">
            <option value="0">全部职位</option>
          </select>
        </div>
      </li>
      <li>
        申请日期：<input type="text" id="startDate" name="startDate" onclick="SelectDate(this)" readonly="readonly" class="scinput"/>--
        <input type="text" name="endDate" id="endDate" onclick="SelectDate(this)" readonly="readonly" class="scinput"/>
      </li>
      <li><input type="button" class="scbtn" value="查询" onclick="query(1)"/></li>
      <li><span class="role-tip" id="roleTip"></span></li>
    </ul>
  </div>
  <table class="imgtable">
    <thead>
      <tr>
        <th>姓名</th>
        <th>申请职位</th>
        <th>申请状态</th>
        <th>申请日期</th>
        <th>操作</th>
      </tr>
    </thead>
    <tbody id="viewData"></tbody>
  </table>
  <div class="pagin" id="pagination"></div>
</div>
</body>
</html>
