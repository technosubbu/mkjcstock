package com.mkjcstock.monitoring.service;

import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.MemoryUsage;
import java.lang.management.RuntimeMXBean;
import java.util.LinkedHashMap;
import java.util.Map;

public class MemoryMonitorService {

    public static Map<String, Object> getMemoryDetails() {

        Map<String, Object> result = new LinkedHashMap<>();

        MemoryMXBean memoryBean =
                ManagementFactory.getMemoryMXBean();

        MemoryUsage heap = memoryBean.getHeapMemoryUsage();
        MemoryUsage nonHeap = memoryBean.getNonHeapMemoryUsage();

        RuntimeMXBean runtime =
                ManagementFactory.getRuntimeMXBean();

        result.put("usedHeap",
                toMB(heap.getUsed()));

        result.put("committedHeap",
                toMB(heap.getCommitted()));

        result.put("maxHeap",
                toMB(heap.getMax()));

        result.put("usedNonHeap",
                toMB(nonHeap.getUsed()));

        result.put("committedNonHeap",
                toMB(nonHeap.getCommitted()));

        result.put("maxNonHeap",
                toMB(nonHeap.getMax()));

        result.put("jvmUptime",
                runtime.getUptime());

        return result;
    }

    private static long toMB(long bytes) {

        return bytes < 0 ? -1 : bytes / (1024 * 1024);
    }
}
