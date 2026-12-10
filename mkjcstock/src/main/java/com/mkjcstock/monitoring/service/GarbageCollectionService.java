package com.mkjcstock.monitoring.service;

import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class GarbageCollectionService {

    public static Map<String, Object> getGCDetails() {

        Map<String, Object> result = new LinkedHashMap<>();

        long youngCount = 0;
        long youngTime = 0;

        long oldCount = 0;
        long oldTime = 0;

        List<GarbageCollectorMXBean> gcBeans =
                ManagementFactory.getGarbageCollectorMXBeans();

        for (GarbageCollectorMXBean gc : gcBeans) {

            String name = gc.getName().toLowerCase();

            long count = Math.max(0, gc.getCollectionCount());
            long time = Math.max(0, gc.getCollectionTime());

            if (name.contains("young")) {

                youngCount += count;
                youngTime += time;

            } else if (name.contains("old")) {

                oldCount += count;
                oldTime += time;
            }
        }

        result.put("youngGCCount", youngCount);
        result.put("youngGCTime", youngTime);

        result.put("oldGCCount", oldCount);
        result.put("oldGCTime", oldTime);

        result.put("totalGCCount",
                youngCount + oldCount);

        result.put("totalGCTime",
                youngTime + oldTime);

        return result;
    }
}
