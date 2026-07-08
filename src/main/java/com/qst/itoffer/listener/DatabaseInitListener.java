package com.qst.itoffer.listener;

import com.qst.itoffer.util.DBInitializer;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

public class DatabaseInitListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        DBInitializer.initializeIfNeeded();
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
    }
}
