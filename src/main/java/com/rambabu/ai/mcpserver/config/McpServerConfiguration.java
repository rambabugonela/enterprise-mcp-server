package com.rambabu.ai.mcpserver.config;

import com.rambabu.ai.mcpserver.tools.ApplicationTool;
import com.rambabu.ai.mcpserver.tools.DatabaseTool;
import com.rambabu.ai.mcpserver.tools.EnvironmentTool;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class McpServerConfiguration {

    @Bean
    ToolCallbackProvider toolCallbackProvider(
            ApplicationTool applicationTool,
            DatabaseTool databaseTool, EnvironmentTool environmentTool) {

        return MethodToolCallbackProvider.builder()
                .toolObjects(
                        applicationTool,
                        databaseTool,
                        environmentTool)
                .build();
    }

}