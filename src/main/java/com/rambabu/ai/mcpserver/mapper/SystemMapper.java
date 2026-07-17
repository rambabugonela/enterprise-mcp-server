package com.rambabu.ai.mcpserver.mapper;

import com.rambabu.ai.mcpserver.domain.SystemInfo;
import com.rambabu.ai.mcpserver.dto.SystemStatus;
import org.springframework.stereotype.Component;

@Component
public class SystemMapper {

    public SystemStatus toSystemStatus(SystemInfo info) {

        return new SystemStatus(
                info.hostName(),
                info.operatingSystem(),
                info.osVersion(),
                info.architecture(),
                info.availableProcessors(),
                info.jvmUptime(),
                info.heapUsedMB(),
                info.heapMaxMB(),
                info.nonHeapUsedMB(),
                info.totalMemoryMB(),
                info.freeMemoryMB());

    }
}