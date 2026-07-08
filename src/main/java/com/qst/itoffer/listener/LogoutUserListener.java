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

    public void sessionDestroyed(HttpSessionEvent event) {
        Object sessionUser = event.getSession().getAttribute("SESSION_USER");
        if (!(sessionUser instanceof User)) {
            return;
        }
        User user = (User) sessionUser;

        ServletContext application = event.getSession().getServletContext();
        Map<String, User> onlineUserMap = getOnlineUserMap(application);
        if (onlineUserMap != null) {
            onlineUserMap.remove(user.getUserLogname());
            application.setAttribute("ONLINE_USER", onlineUserMap);
        }

        Map<String, HttpSession> onlineSessionMap = getOnlineSessionMap(application);
        if (onlineSessionMap != null) {
            onlineSessionMap.remove(user.getUserLogname());
            application.setAttribute("ONLINE_SESSION", onlineSessionMap);
        }
    }

    @SuppressWarnings("unchecked")
    private Map<String, User> getOnlineUserMap(ServletContext application) {
        Object value = application.getAttribute("ONLINE_USER");
        return value instanceof Map ? (Map<String, User>) value : null;
    }

    @SuppressWarnings("unchecked")
    private Map<String, HttpSession> getOnlineSessionMap(ServletContext application) {
        Object value = application.getAttribute("ONLINE_SESSION");
        return value instanceof Map ? (Map<String, HttpSession>) value : null;
    }
}
