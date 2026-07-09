package com.qst.itoffer.servlet;

import com.qst.itoffer.bean.User;
import com.qst.itoffer.dao.UserDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Map;
import java.util.Optional;

@WebServlet("/UserServlet")
public class UserServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public UserServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        String type = request.getParameter("type");
        HttpSession session = request.getSession();
        if("login".equals(type)){
            String userLogname = request.getParameter("userLogname");
            String userPwd = request.getParameter("userPwd");
            UserDAO dao = new UserDAO();
            Optional<User> user = dao.login(userLogname, userPwd);
            if(user.isPresent()){
                request.getSession().setAttribute("SESSION_USER", user.get());
                response.sendRedirect("manage/main.jsp");
            }else{
                request.setAttribute("msg", "请检查用户名或密码是否正确");
                request.getRequestDispatcher("login.jsp").forward(request, response);
                return ;

            }
        }else if("logout".equals(type)){ // 用户退出
            // 用户本次会话失效
            request.getSession().invalidate();
            // 返回登陆页面
            out.print("<script type='text/javascript'>");
            out.print("window.location='login.jsp';");
            out.print("</script>");
        }else if("forceLogout".equals(type)){
            int userId = Integer.parseInt(request.getParameter("userId"));
            forceLogout(userId);
            response.sendRedirect("manage/userOnline.jsp");
        }else if("Code".equals(type)){
            String xs=request.getParameter("x");
            String ys=request.getParameter("y");
            Integer x=Integer.parseInt(xs);
            Integer y=Integer.parseInt(ys);
            Object xyValue = session.getAttribute("xy");
            if (!(xyValue instanceof int[])) {
                out.print("faild");
                return;
            }
            int[]xy= (int[]) xyValue;
            if(x>xy[0]-10&&x<xy[0]+50&&y>xy[1]-50&&y<xy[1]+10){
                session.setAttribute("successCode", "true");
                session.setAttribute("errMsg", null);
                out.print("success");
                return ;
            }
            session.setAttribute("successCode", "false");
            session.setAttribute("errMsg", "请重新点击");
            session.setAttribute("Character", null);
            out.print("faild");
            return ;
        }else if("updateSelect".equals(type)){
            int uid = Integer.parseInt(request.getParameter("userId"));
            UserDAO dao = new UserDAO();
            User user = dao.selectById(uid);
            request.setAttribute("user", user);
            request.getRequestDispatcher("manage/userUpdate.jsp").forward(request, response);
        }else if("update".equals(type)){
            User user = new User();
            user.setUserId(parseInt(request.getParameter("userId"), 0));
            user.setUserRealname(request.getParameter("userRealname"));
            user.setUserEmail(request.getParameter("userEmail"));
            user.setUserRole(parseInt(request.getParameter("userRole"), 1));
            user.setUserState(parseInt(request.getParameter("userState"), 1));
            user.setUserCompanyId(parseInt(request.getParameter("userCompanyId"), 0));
            UserDAO dao = new UserDAO();
            dao.update(user);
            response.sendRedirect("manage/userList.jsp");
        }else if("deleteSelect".equals(type)){
            int uid = Integer.parseInt(request.getParameter("userId"));
            UserDAO dao = new UserDAO();
            dao.delete(uid);
            response.sendRedirect("manage/userList.jsp");
        }else if("changePassword".equals(type)){
            User user = getSessionUser(session);
            String oldPwd = request.getParameter("oldPwd");
            String newPwd = request.getParameter("newPwd");
            String confirmPwd = request.getParameter("confirmPwd");
            if (user == null) {
                response.sendRedirect("login.jsp");
                return;
            }
            if (newPwd == null || !newPwd.equals(confirmPwd)) {
                request.setAttribute("msg", "两次输入的新密码不一致");
                request.getRequestDispatcher("manage/passwordUpdate.jsp").forward(request, response);
                return;
            }
            UserDAO dao = new UserDAO();
            boolean success = dao.changePassword(user.getUserId(), oldPwd, newPwd);
            request.setAttribute("msg", success ? "密码修改成功" : "原密码错误，修改失败");
            request.getRequestDispatcher("manage/passwordUpdate.jsp").forward(request, response);
        }else if("roleCount".equals(type)){
            UserDAO dao = new UserDAO();
            request.setAttribute("roleCount", dao.countByRole());
            request.getRequestDispatcher("manage/userRoleCount.jsp").forward(request, response);
        }
    }

    @SuppressWarnings("unchecked")
    private void forceLogout(int userId) {
        Map<String, User> onlineUserMap = getOnlineUserMap();
        Map<String, HttpSession> onlineSessionMap = getOnlineSessionMap();
        if (onlineUserMap == null || onlineSessionMap == null) {
            return;
        }

        String targetLogname = null;
        for (Map.Entry<String, User> entry : onlineUserMap.entrySet()) {
            if (entry.getValue().getUserId() == userId) {
                targetLogname = entry.getKey();
                break;
            }
        }
        if (targetLogname == null) {
            return;
        }

        HttpSession targetSession = onlineSessionMap.get(targetLogname);
        if (targetSession != null) {
            targetSession.invalidate();
        } else {
            onlineUserMap.remove(targetLogname);
            onlineSessionMap.remove(targetLogname);
        }
    }

    private User getSessionUser(HttpSession session) {
        Object value = session.getAttribute("SESSION_USER");
        return value instanceof User ? (User) value : null;
    }

    private int parseInt(String value, int defaultValue) {
        if (value == null || value.trim().length() == 0) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    @SuppressWarnings("unchecked")
    private Map<String, User> getOnlineUserMap() {
        Object value = getServletContext().getAttribute("ONLINE_USER");
        return value instanceof Map ? (Map<String, User>) value : null;
    }

    @SuppressWarnings("unchecked")
    private Map<String, HttpSession> getOnlineSessionMap() {
        Object value = getServletContext().getAttribute("ONLINE_SESSION");
        return value instanceof Map ? (Map<String, HttpSession>) value : null;
    }
}
