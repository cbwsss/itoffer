package com.qst.itoffer.listener;

import com.qst.itoffer.dao.CompanyDAO;

import javax.servlet.ServletRequestEvent;
import javax.servlet.ServletRequestListener;
import javax.servlet.annotation.WebListener;
import javax.servlet.http.HttpServletRequest;

@WebListener
public class CompanyViewCountListener implements ServletRequestListener {

    public CompanyViewCountListener() {
    }

    public void requestDestroyed(ServletRequestEvent sre) {
    }

    public void requestInitialized(ServletRequestEvent sre) {
        if (!(sre.getServletRequest() instanceof HttpServletRequest)) {
            return;
        }
        HttpServletRequest request = (HttpServletRequest) sre.getServletRequest();
        String requestURI = request.getRequestURI();
        String type = request.getParameter("type");
        String id = request.getParameter("id");

        if (requestURI.indexOf("CompanyViewServlet") >= 0 && "select".equals(type)
                && id != null && !"".equals(id)) {
            CompanyDAO dao = new CompanyDAO();
            dao.updateCompanyViewCount(Integer.parseInt(id));
        }
    }
}
