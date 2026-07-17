package com.rambabu.ai.mcpserver.mapper;

import com.rambabu.ai.mcpserver.domain.ApplicationInfo;
import com.rambabu.ai.mcpserver.dto.ApplicationStatus;
import org.springframework.stereotype.Component;

@Component
public class DefaultApplicationMapper implements ApplicationMapper {

    @Override
    public ApplicationStatus toApplicationStatus(ApplicationInfo info) {

        return new ApplicationStatus(
                info.applicationName(),
                info.status(),
                info.version(),
                info.timestamp());

    }

}
