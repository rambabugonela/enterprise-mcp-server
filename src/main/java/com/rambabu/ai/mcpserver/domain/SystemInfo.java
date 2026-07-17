package com.rambabu.ai.mcpserver.domain;

import lombok.Builder;

@Builder
public record SystemInfo(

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