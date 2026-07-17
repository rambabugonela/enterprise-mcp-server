package com.rambabu.ai.mcpserver.service;

import com.rambabu.ai.mcpserver.domain.SystemInfo;
import org.springframework.stereotype.Service;

import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.MemoryUsage;
import java.lang.management.RuntimeMXBean;
import java.net.InetAddress;

@Service
public class SystemService {

    public SystemInfo systemStatus() {

        Runtime runtime = Runtime.getRuntime();

        RuntimeMXBean runtimeMXBean =
                ManagementFactory.getRuntimeMXBean();

        MemoryMXBean memoryMXBean =
                ManagementFactory.getMemoryMXBean();

        MemoryUsage heap = memoryMXBean.getHeapMemoryUsage();

        MemoryUsage nonHeap = memoryMXBean.getNonHeapMemoryUsage();

        String hostName = "Unknown";

        try {
            hostName = InetAddress.getLocalHost().getHostName();
        }
        catch (Exception ignored) {
        }

        return SystemInfo.builder()
                .hostName(hostName)
                .operatingSystem(System.getProperty("os.name"))
                .osVersion(System.getProperty("os.version"))
                .architecture(System.getProperty("os.arch"))
                .availableProcessors(runtime.availableProcessors())
                .jvmUptime(runtimeMXBean.getUptime())
                .heapUsedMB(heap.getUsed() / (1024 * 1024))
                .heapMaxMB(heap.getMax() / (1024 * 1024))
                .nonHeapUsedMB(nonHeap.getUsed() / (1024 * 1024))
                .totalMemoryMB(runtime.totalMemory() / (1024 * 1024))
                .freeMemoryMB(runtime.freeMemory() / (1024 * 1024))
                .build();

    }

}