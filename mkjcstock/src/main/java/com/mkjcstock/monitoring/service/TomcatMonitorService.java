package com.mkjcstock.monitoring.service;

import java.lang.management.ManagementFactory;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

import javax.management.MBeanServer;
import javax.management.MBeanServerFactory;
import javax.management.ObjectName;

public class TomcatMonitorService {

    public static Map<String, Object> getTomcatDetails() {

        Map<String, Object> result = new LinkedHashMap<>();

        result.put("activeThreads", Thread.activeCount());

        result.put("totalThreads",
                ManagementFactory.getThreadMXBean()
                        .getThreadCount());

        result.put("peakThreads",
                ManagementFactory.getThreadMXBean()
                        .getPeakThreadCount());

        int currentThreads = 0;
        int busyThreads = 0;
        int maxThreads = 0;

        long requestCount = 0;
        long errorCount = 0;
        long processingTime = 0;

        try {

            Set<MBeanServer> servers =
                    Set.copyOf(MBeanServerFactory.findMBeanServer(null));

            // Also inspect the platform MBean server.
            java.util.List<MBeanServer> allServers =
                    new java.util.ArrayList<>(servers);

            MBeanServer platform =
                    ManagementFactory.getPlatformMBeanServer();

            if (!allServers.contains(platform)) {
                allServers.add(platform);
            }

            for (MBeanServer server : allServers) {

                Set<ObjectName> pools = server.queryNames(
                        new ObjectName("Catalina:type=ThreadPool,*"),
                        null);

                for (ObjectName name : pools) {

                    currentThreads += getInt(server, name,
                            "currentThreadCount");

                    busyThreads += getInt(server, name,
                            "currentThreadsBusy");

                    maxThreads += getInt(server, name,
                            "maxThreads");
                }

                Set<ObjectName> processors = server.queryNames(
                        new ObjectName(
                                "Catalina:type=GlobalRequestProcessor,*"),
                        null);

                for (ObjectName name : processors) {

                    requestCount += getLong(server, name,
                            "requestCount");

                    errorCount += getLong(server, name,
                            "errorCount");

                    processingTime += getLong(server, name,
                            "processingTime");
                }
            }

        } catch (Exception e) {

            // JMX metrics may not be available in every Tomcat setup.
        }

        result.put("currentThreads", currentThreads);
        result.put("busyThreads", busyThreads);
        result.put("maxThreads", maxThreads);

        result.put("requestCount", requestCount);
        result.put("errorCount", errorCount);
        result.put("processingTime", processingTime);

        return result;
    }

    private static int getInt(
            MBeanServer server,
            ObjectName name,
            String attribute) {

        try {
            Object value = server.getAttribute(name, attribute);
            return ((Number) value).intValue();
        } catch (Exception e) {
            return 0;
        }
    }

    private static long getLong(
            MBeanServer server,
            ObjectName name,
            String attribute) {

        try {
            Object value = server.getAttribute(name, attribute);
            return ((Number) value).longValue();
        } catch (Exception e) {
            return 0;
        }
    }
}
