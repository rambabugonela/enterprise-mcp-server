package com.rambabu.ai.mcpserver.config;

import com.rambabu.ai.mcpserver.tools.*;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class McpServerConfiguration {

    @Bean
    ToolCallbackProvider toolCallbackProvider(
            ApplicationTool applicationTool,
            DatabaseTool databaseTool, EnvironmentTool environmentTool,
            SystemTool systemTool,
            GitTool gitTool) {

        return MethodToolCallbackProvider.builder()
                .toolObjects(
                        applicationTool,
                        databaseTool,
                        environmentTool,
                        systemTool,
                        gitTool)
                .build();
    }

}