package com.rambabu.ai.mcpserver.tools;

import com.rambabu.ai.mcpserver.domain.ApplicationInfo;
import com.rambabu.ai.mcpserver.dto.ApplicationStatus;
import com.rambabu.ai.mcpserver.mapper.ApplicationMapper;
import com.rambabu.ai.mcpserver.service.ApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ApplicationTool {

    private final ApplicationService applicationService;
    private final ApplicationMapper applicationMapper;

    @Tool(description = "Returns application status")
    public ApplicationStatus applicationStatus(){

        return applicationMapper.toApplicationStatus(applicationService.applicationStatus());

    }

}