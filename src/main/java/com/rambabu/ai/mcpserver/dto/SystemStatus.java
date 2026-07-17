package com.rambabu.ai.mcpserver.dto;

public record SystemStatus(

        String hostName,

        String operatingSystem,

        String osVersion,

        String architecture,

        int availableProcessors,

        long jvmUptime,

        long heapUsedMB,

        long heapMaxMB,

        long nonHeapUsedMB,

        long totalMemoryMB,

        long freeMemoryMB

) {
}