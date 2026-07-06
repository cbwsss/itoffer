package com.qst.itoffer.listener;

import com.qst.itoffer.bean.User;

import java.util.Hashtable;
import java.util.Map;

import javax.servlet.ServletContext;
import javax.servlet.annotation.WebListener;
import javax.servlet.http.HttpSession;
import javax.servlet.http.HttpSessionAttributeListener;
import javax.servlet.http.HttpSessionBindingEvent;

@WebListener
public class OnlineUsersListener implements HttpSessionAttributeListener {
    @SuppressWarnings("unchecked")
    public void attributeAdded(HttpSessionBindingEvent event) {
        if ("SESSION_USER".equals(event.getName())) {
            User user = (User) event.getValue();
            ServletContext application = event.getSession().getServletContext();

            Map<String, User> onlineUserMap =
                    (Map<String, User>) application.getAttribute("ONLINE_USER");
            if (onlineUserMap == null) {
                onlineUserMap = new Hashtable<String, User>();
            }
            onlineUserMap.put(user.getUserLogname(), user);
            application.setAttribute("ONLINE_USER", onlineUserMap);

            Map<String, HttpSession> onlineSessionMap =
                    (Map<String, HttpSession>) application.getAttribute("ONLINE_SESSION");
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

    @SuppressWarnings("unchecked")
    private void removeOnlineUser(HttpSessionBindingEvent event) {
        if (!"SESSION_USER".equals(event.getName())) {
            return;
        }
        User user = (User) event.getValue();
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

    @SuppressWarnings("unchecked")
    private void addOnlineUser(HttpSessionBindingEvent event, User user) {
        ServletContext application = event.getSession().getServletContext();

        Map<String, User> onlineUserMap =
                (Map<String, User>) application.getAttribute("ONLINE_USER");
        if (onlineUserMap == null) {
            onlineUserMap = new Hashtable<String, User>();
        }
        onlineUserMap.put(user.getUserLogname(), user);
        application.setAttribute("ONLINE_USER", onlineUserMap);

        Map<String, HttpSession> onlineSessionMap =
                (Map<String, HttpSession>) application.getAttribute("ONLINE_SESSION");
        if (onlineSessionMap == null) {
            onlineSessionMap = new Hashtable<String, HttpSession>();
        }
        onlineSessionMap.put(user.getUserLogname(), event.getSession());
        application.setAttribute("ONLINE_SESSION", onlineSessionMap);
    }
}
