package com.mkjcstock.monitoring.listener;

import java.util.concurrent.atomic.AtomicInteger;

import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;

@WebListener
public class SessionMonitorListener implements HttpSessionListener {

    private static final AtomicInteger ACTIVE_SESSIONS =
            new AtomicInteger(0);

    @Override
    public void sessionCreated(HttpSessionEvent event) {

        ACTIVE_SESSIONS.incrementAndGet();
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent event) {

        ACTIVE_SESSIONS.updateAndGet(
                count -> Math.max(0, count - 1)
        );
    }

    public static int getActiveSessions() {

        return ACTIVE_SESSIONS.get();
    }
}
