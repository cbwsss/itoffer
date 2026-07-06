package com.qst.itoffer.listener;

import com.qst.itoffer.bean.User;

import java.util.Map;

import javax.servlet.ServletContext;
import javax.servlet.annotation.WebListener;
import javax.servlet.http.HttpSession;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

@WebListener
public class LogoutUserListener implements HttpSessionListener {
    public void sessionCreated(HttpSessionEvent event) {
    }

    @SuppressWarnings("unchecked")
    public void sessionDestroyed(HttpSessionEvent event) {
        User user = (User) event.getSession().getAttribute("SESSION_USER");
        if (user == null) {
            return;
        }

        ServletContext application = event.getSession().getServletContext();
        Map<String, User> onlineUserMap =
                (Map<String, User>) application.getAttribute("ONLINE_USER");
        if (onlineUserMap != null) {
            onlineUserMap.remove(user.getUserLogname());
            application.setAttribute("ONLINE_USER", onlineUserMap);
        }

        Map<String, HttpSession> onlineSessionMap =
                (Map<String, HttpSession>) application.getAttribute("ONLINE_SESSION");
        if (onlineSessionMap != null) {
            onlineSessionMap.remove(user.getUserLogname());
            application.setAttribute("ONLINE_SESSION", onlineSessionMap);
        }
    }
}
