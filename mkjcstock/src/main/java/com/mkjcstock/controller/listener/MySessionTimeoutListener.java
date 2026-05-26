package com.mkjcstock.controller.listener;


import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;

@WebListener
public class MySessionTimeoutListener implements HttpSessionListener {

   
    private final SessionTrackerRepository repository = new SessionTrackerRepository();

    @Override
    public void sessionCreated(HttpSessionEvent se) {
        
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent se) {
        String jsessionId = se.getSession().getId();
        
       
        repository.logSessionTimeout(jsessionId);
    }
}
