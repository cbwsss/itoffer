package com.qst.itoffer.listener;

import com.qst.itoffer.bean.User;

import javax.servlet.ServletContext;
import javax.servlet.annotation.WebListener;
import javax.servlet.http.HttpSession;
import javax.servlet.http.HttpSessionAttributeListener;
import javax.servlet.http.HttpSessionBindingEvent;
import java.util.Hashtable;
import java.util.Map;

@WebListener
public class OnlineUsersListener implements HttpSessionAttributeListener {
    public void attributeAdded(HttpSessionBindingEvent event) {
        if ("SESSION_USER".equals(event.getName())) {
            if (!(event.getValue() instanceof User)) {
                return;
            }
            User user = (User) event.getValue();
            ServletContext application = event.getSession().getServletContext();

            Map<String, User> onlineUserMap = getOnlineUserMap(application);
            if (onlineUserMap == null) {
                onlineUserMap = new Hashtable<String, User>();
            }
            onlineUserMap.put(user.getUserLogname(), user);
            application.setAttribute("ONLINE_USER", onlineUserMap);

            Map<String, HttpSession> onlineSessionMap = getOnlineSessionMap(application);
            if (onlineSessionMap == null) {
                onlineSessionMap = new Hashtable<String, HttpSession>();
            }
            onlineSessionMap.put(user.getUserLogname(), event.getSession());
            application.setAttribute("ONLINE_SESSION", onlineSessionMap);
        }
    }

    public void attributeRemoved(HttpSessionBindingEvent event) {
        removeOnlineUser(event);
    }

    public void attributeReplaced(HttpSessionBindingEvent event) {
        removeOnlineUser(event);
        Object value = event.getSession().getAttribute("SESSION_USER");
        if (value instanceof User) {
            addOnlineUser(event, (User) value);
        }
    }

    private void removeOnlineUser(HttpSessionBindingEvent event) {
        if (!"SESSION_USER".equals(event.getName())) {
            return;
        }
        if (!(event.getValue() instanceof User)) {
            return;
        }
        User user = (User) event.getValue();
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

    private void addOnlineUser(HttpSessionBindingEvent event, User user) {
        ServletContext application = event.getSession().getServletContext();

        Map<String, User> onlineUserMap = getOnlineUserMap(application);
        if (onlineUserMap == null) {
            onlineUserMap = new Hashtable<String, User>();
        }
        onlineUserMap.put(user.getUserLogname(), user);
        application.setAttribute("ONLINE_USER", onlineUserMap);

        Map<String, HttpSession> onlineSessionMap = getOnlineSessionMap(application);
        if (onlineSessionMap == null) {
            onlineSessionMap = new Hashtable<String, HttpSession>();
        }
        onlineSessionMap.put(user.getUserLogname(), event.getSession());
        application.setAttribute("ONLINE_SESSION", onlineSessionMap);
    }

    @SuppressWarnings("unchecked")
    private Map<String, User> getOnlineUserMap(ServletContext application) {
        Object value = application.getAttribute("ONLINE_USER");
        return value instanceof Map ? (Map<String, User>) value : new Hashtable<String, User>();
    }

    @SuppressWarnings("unchecked")
    private Map<String, HttpSession> getOnlineSessionMap(ServletContext application) {
        Object value = application.getAttribute("ONLINE_SESSION");
        return value instanceof Map ? (Map<String, HttpSession>) value : new Hashtable<String, HttpSession>();
    }
}
