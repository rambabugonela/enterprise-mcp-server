package com.rambabu.ai.mcpserver.tools;

import com.rambabu.ai.mcpserver.dto.EnvironmentStatus;
import com.rambabu.ai.mcpserver.mapper.EnvironmentMapper;
import com.rambabu.ai.mcpserver.service.EnvironmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class EnvironmentTool {

    private final EnvironmentService environmentService;
    private final EnvironmentMapper environmentMapper;
    @Tool(description = """
        Returns the live runtime environment of the currently running application,
        including application name, version, active Spring profile, server port,
        Java version, operating system, Spring Boot version, AI provider,
        and configured AI model.
        
        Use this tool whenever a user asks about the current runtime,
        deployment environment, server configuration,
        application configuration,
        or execution platform.
        """)
    public EnvironmentStatus getEnvironmentStatus(){
        return environmentMapper.toEnvironmentStatus(environmentService.environmentStatus());

    }
}
