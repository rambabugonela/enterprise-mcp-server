package com.rambabu.ai.mcpserver.tools;

import com.rambabu.ai.mcpserver.dto.SystemStatus;
import com.rambabu.ai.mcpserver.mapper.SystemMapper;
import com.rambabu.ai.mcpserver.service.SystemService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SystemTool {

    private final SystemService systemService;

    private final SystemMapper systemMapper;

    @Tool(description = """
            Returns the live JVM and operating system resource utilization,
            including CPU information, memory usage, JVM heap statistics,
            available processors, system uptime and host information.
            """)
    public SystemStatus getSystemStatus() {

        return systemMapper.toSystemStatus(
                systemService.systemStatus());

    }

}