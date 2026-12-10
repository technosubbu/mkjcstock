package com.mkjcstock.monitoring.service;

import java.io.File;
import java.lang.management.ManagementFactory;
import java.util.LinkedHashMap;
import java.util.Map;

import com.sun.management.OperatingSystemMXBean;

public class SystemMonitorService {

    public static Map<String, Object> getSystemDetails() {

        Map<String, Object> result = new LinkedHashMap<>();

        java.lang.management.OperatingSystemMXBean baseOS =
                ManagementFactory.getOperatingSystemMXBean();

        result.put("osName", baseOS.getName());
        result.put("osVersion", baseOS.getVersion());
        result.put("availableProcessors",
                baseOS.getAvailableProcessors());

        if (baseOS instanceof OperatingSystemMXBean) {

            OperatingSystemMXBean os =
                    (OperatingSystemMXBean) baseOS;

            long totalRAM = os.getTotalMemorySize();
            long freeRAM = os.getFreeMemorySize();

            long totalSwap = os.getTotalSwapSpaceSize();
            long freeSwap = os.getFreeSwapSpaceSize();

            result.put("totalRAM", toMB(totalRAM));
            result.put("freeRAM", toMB(freeRAM));
            result.put("usedRAM", toMB(totalRAM - freeRAM));

            result.put("totalSwap", toMB(totalSwap));
            result.put("freeSwap", toMB(freeSwap));
            result.put("usedSwap", toMB(totalSwap - freeSwap));

            double cpuLoad = os.getCpuLoad();

            result.put("cpuUsage",
                    cpuLoad < 0 ? -1 : Math.round(cpuLoad * 10000.0) / 100.0);

        } else {

            result.put("totalRAM", -1);
            result.put("freeRAM", -1);
            result.put("usedRAM", -1);
            result.put("totalSwap", -1);
            result.put("freeSwap", -1);
            result.put("usedSwap", -1);
            result.put("cpuUsage", -1);
        }

        File root = new File("/");

        long totalDisk = root.getTotalSpace();
        long freeDisk = root.getUsableSpace();

        result.put("totalDisk", toGB(totalDisk));
        result.put("freeDisk", toGB(freeDisk));
        result.put("usedDisk", toGB(totalDisk - freeDisk));

        return result;
    }

    private static long toMB(long bytes) {
        return bytes / (1024 * 1024);
    }

    private static double toGB(long bytes) {
        return Math.round(
                (bytes / (1024.0 * 1024 * 1024)) * 100.0
        ) / 100.0;
    }
}
