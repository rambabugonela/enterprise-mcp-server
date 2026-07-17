package com.rambabu.ai.mcpserver.service;

import com.rambabu.ai.mcpserver.domain.ApplicationInfo;
import com.rambabu.ai.mcpserver.dto.ApplicationState;
import com.rambabu.ai.mcpserver.dto.ApplicationStatus;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class ApplicationService {

    //No DTOs inside Service anymore.
    @Tool(description = "Returns application status")
    public ApplicationInfo applicationStatus() {

        return new ApplicationInfo(
                "Enterprise MCP Server",
                ApplicationState.RUNNING,
                "1.0",
                Instant.now());

    }
}
