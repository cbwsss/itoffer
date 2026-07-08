<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme() + "://" + request.getServerName() + ":"
        + request.getServerPort() + path + "/";
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>简历基本信息 - ITOffer</title>
<base href="<%=basePath%>">
<link href="css/base.css" type="text/css" rel="stylesheet" />
<link href="css/resume.css" type="text/css" rel="stylesheet" />
<script src="js/Calendar6.js" type="text/javascript" language="javascript"></script>
<script type="text/javascript">
    function validate() {
        var realname = document.getElementById("realname");
        var telephone = document.getElementById("telephone");
        var email = document.getElementById("email");
        var emailPattern = /^([a-zA-Z0-9_-])+@([a-zA-Z0-9_-])+(.[a-zA-Z0-9_-])+/;
        var phonePattern = /^1[3-9]\d{9}$/;

        if (realname.value == "") {
            alert("姓名不能为空！");
            realname.focus();
            return false;
        }
        if (telephone.value == "") {
            alert("手机不能为空！");
            telephone.focus();
            return false;
        } else if (!phonePattern.test(telephone.value)) {
            alert("请输入11位中国大陆手机号，例如：13812345678。");
            telephone.focus();
            return false;
        }
        if (email.value == "") {
            alert("邮箱不能为空！");
            email.focus();
            return false;
        } else if (!emailPattern.test(email.value)) {
            alert("邮箱格式不正确！");
            email.focus();
            return false;
        }
        return true;
    }
</script>
</head>
<body>
    <jsp:include page="../top.jsp"></jsp:include>

    <div class="resume_con">
        <div class="user_operate">
            <ul style="float: left">
                <li><a href="ResumeBasicinfoServlet?type=select">我的简历</a></li>
                <li class="tn-tabs-selected"><a href="JobApplyServlet?type=myapply">我的申请</a></li>
            </ul>
            <div class="clear"></div>
        </div>
        <div class="resume_main">
            <div class="resume_left">
                <div class="resume_title">
                    <div style="float: left">基本信息</div>
                </div>
                <div class="all_resume" style="text-align: center;" align="center">
                    <form action="ResumeBasicinfoServlet?type=add" method="post" onsubmit="return validate();">
                        <div class="table_style" style="margin-left:150px;">
                            <table width="350" border="0" cellpadding="3" cellspacing="1" bgcolor="#EEEEEE">
                                <tr>
                                    <td width="110" align="right" bgcolor="#F8F8F8">姓名：</td>
                                    <td bgcolor="#F8F8F8" align="left"><input type="text" id="realname" name="realName"><font style="color: red">*</font></td>
                                </tr>
                            </table>
                            <div class="he"></div>
                            <table width="350" border="0" cellpadding="3" cellspacing="1" bgcolor="#EEEEEE">
                                <tr>
                                    <td width="110" align="right" bgcolor="#F8F8F8">性别：</td>
                                    <td bgcolor="#F8F8F8" align="left">
                                        <input type="radio" name="gender" checked="checked" value="男">男&nbsp;&nbsp;
                                        <input type="radio" name="gender" value="女">女
                                    </td>
                                </tr>
                            </table>
                            <div class="he"></div>
                            <table width="350" border="0" cellpadding="3" cellspacing="1" bgcolor="#EEEEEE">
                                <tr>
                                    <td width="110" align="right" bgcolor="#F8F8F8">出生日期：</td>
                                    <td bgcolor="#F8F8F8" align="left"><input name="birthday" type="text" id="birthday" onclick="SelectDate(this)" readonly="readonly" /></td>
                                </tr>
                            </table>
                            <div class="he"></div>
                            <table width="350" border="0" cellpadding="3" cellspacing="1" bgcolor="#EEEEEE">
                                <tr>
                                    <td width="110" align="right" bgcolor="#F8F8F8">当前所在地：</td>
                                    <td bgcolor="#F8F8F8" align="left"><input type="text" name="currentLoc"></td>
                                </tr>
                            </table>
                            <div class="he"></div>
                            <table width="350" border="0" cellpadding="3" cellspacing="1" bgcolor="#EEEEEE">
                                <tr>
                                    <td width="110" align="right" bgcolor="#F8F8F8">户口所在地：</td>
                                    <td bgcolor="#F8F8F8" align="left"><input type="text" name="residentLoc"></td>
                                </tr>
                            </table>
                            <div class="he"></div>
                            <table width="350" border="0" cellpadding="3" cellspacing="1" bgcolor="#EEEEEE">
                                <tr>
                                    <td width="110" align="right" bgcolor="#F8F8F8">手机：</td>
                                    <td bgcolor="#F8F8F8" align="left"><input type="tel" id="telephone" name="telephone" maxlength="11" placeholder="请输入11位手机号，如13812345678"><font style="color: red">*</font></td>
                                </tr>
                            </table>
                            <div class="he"></div>
                            <table width="350" border="0" cellpadding="3" cellspacing="1" bgcolor="#EEEEEE">
                                <tr>
                                    <td width="110" align="right" bgcolor="#F8F8F8">邮件：</td>
                                    <td bgcolor="#F8F8F8" align="left"><input type="text" id="email" name="email"><font style="color: red">*</font></td>
                                </tr>
                            </table>
                            <div class="he"></div>
                            <table width="350" border="0" cellpadding="3" cellspacing="1" bgcolor="#EEEEEE">
                                <tr>
                                    <td width="110" align="right" bgcolor="#F8F8F8">求职意向：</td>
                                    <td bgcolor="#F8F8F8" align="left"><input type="text" name="jobIntension"></td>
                                </tr>
                            </table>
                            <div class="he"></div>
                            <table width="350" border="0" cellpadding="3" cellspacing="1" bgcolor="#EEEEEE">
                                <tr>
                                    <td width="110" align="right" bgcolor="#F8F8F8">工作经验：</td>
                                    <td bgcolor="#F8F8F8" align="left">
                                        <select name="jobExperience">
                                            <option value="0">请选择</option>
                                            <option value="刚刚参加工作">刚刚参加工作</option>
                                            <option value="已工作一年">已工作一年</option>
                                            <option value="已工作二年">已工作二年</option>
                                            <option value="已工作三年">已工作三年</option>
                                            <option value="已工作三年以上">已工作三年以上</option>
                                        </select>
                                    </td>
                                </tr>
                            </table>
                            <div class="he"></div>
                            <div align="center">
                                <input name="" type="submit" class="save1" value="保存">
                                <input name="" type="reset" class="cancel2" value="取消">
                            </div>
                        </div>
                    </form>
                </div>
            </div>

            <iframe src="applicant/resume_right.jsp" width="297" height="440" scrolling="no" frameborder="0"></iframe>
            <div style="clear: both"></div>
        </div>
    </div>

    <jsp:include page="/foot.jsp"></jsp:include>
</body>
</html>
