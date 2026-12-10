package com.mkjcstock.monitoring.service;

import java.util.LinkedHashMap;
import java.util.Map;

import com.mkjcstock.dao.connection.DBConnection;

public class DatabaseMonitorService {

    public static Map<String, Object> getDatabaseDetails() {

        Map<String, Object> result = new LinkedHashMap<>();

        try {

            result.put("activeConnections",
                    DBConnection.getActiveConnections());

            result.put("idleConnections",
                    DBConnection.getIdleConnections());

            result.put("totalConnections",
                    DBConnection.getTotalConnections());

            result.put("waitingThreads",
                    DBConnection.getWaitingThreads());

            result.put("maxConnections",
                    DBConnection.getMaximumConnections());

            result.put("databaseStatus", "AVAILABLE");

        } catch (Exception e) {

            result.put("databaseStatus", "ERROR");

            result.put("error", "Unable to read connection pool metrics");
        }

        return result;
    }
}
