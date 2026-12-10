package com.mkjcstock.monitoring.servlet;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.monitoring.service.MemoryMonitorService;
import com.mkjcstock.monitoring.service.TomcatMonitorService;
import com.mkjcstock.monitoring.service.GarbageCollectionService;
import com.mkjcstock.monitoring.service.DatabaseMonitorService;
import com.mkjcstock.monitoring.service.SystemMonitorService;
import com.mkjcstock.monitoring.listener.SessionMonitorListener;

@WebServlet("/SystemMonitorServletDetails")
public class SystemMonitorServletDetails extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final Logger log =
            LogManager.getLogger(SystemMonitorServletDetails.class);

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        response.setHeader("Cache-Control", "no-store, no-cache, must-revalidate");

        Map<String, Object> result = new LinkedHashMap<>();

        try {
            result.put("status", "success");
            result.put("memory",
                    MemoryMonitorService.getMemoryDetails());
            result.put("garbageCollection",
                    GarbageCollectionService.getGCDetails());
            result.put("tomcat",
                    TomcatMonitorService.getTomcatDetails());
            result.put("database",
                    DatabaseMonitorService.getDatabaseDetails());
            result.put("system",
                    SystemMonitorService.getSystemDetails());
            result.put("activeSessions",
                    SessionMonitorListener.getActiveSessions());
        } catch (Exception e) {

            log.error("ERP monitoring data collection failed", e);

            response.setStatus(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR);

            result.clear();
            result.put("status", "error");
            result.put("message", "Unable to collect monitoring information");
        }

        response.getWriter().write(toJson(result));
    }

    // Simple JSON serializer; no additional JSON library required.

    private String toJson(Object object) {

        if (object == null) {
            return "null";
        }

        if (object instanceof Map<?, ?>) {

            StringBuilder json = new StringBuilder("{");

            Map<?, ?> map = (Map<?, ?>) object;

            boolean first = true;

            for (Map.Entry<?, ?> entry : map.entrySet()) {

                if (!first) {
                    json.append(",");
                }

                json.append(quote(String.valueOf(entry.getKey())));
                json.append(":");
                json.append(toJson(entry.getValue()));

                first = false;
            }

            return json.append("}").toString();
        }

        if (object instanceof Number || object instanceof Boolean) {
            return object.toString();
        }

        return quote(String.valueOf(object));
    }

    private String quote(String value) {

        StringBuilder result = new StringBuilder("\"");

        for (char c : value.toCharArray()) {

            switch (c) {

                case '"':
                    result.append("\\\"");
                    break;

                case '\\':
                    result.append("\\\\");
                    break;

                case '\n':
                    result.append("\\n");
                    break;

                case '\r':
                    result.append("\\r");
                    break;

                case '\t':
                    result.append("\\t");
                    break;

                default:
                    if (c < 0x20) {
                        result.append(String.format("\\u%04x", (int) c));
                    } else {
                        result.append(c);
                    }
            }
        }

        return result.append("\"").toString();
    }
}
