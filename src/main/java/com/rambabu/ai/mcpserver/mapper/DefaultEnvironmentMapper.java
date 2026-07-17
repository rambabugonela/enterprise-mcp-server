package com.rambabu.ai.mcpserver.mapper;

import com.rambabu.ai.mcpserver.domain.EnvironmentInfo;
import com.rambabu.ai.mcpserver.dto.EnvironmentStatus;
import org.springframework.stereotype.Component;

@Component
public class DefaultEnvironmentMapper implements EnvironmentMapper {


    @Override
    public EnvironmentStatus toEnvironmentStatus(EnvironmentInfo environmentInfo) {
        return new EnvironmentStatus(

                environmentInfo.applicationName(),
                environmentInfo.applicationVersion(),
                environmentInfo.activeProfile(),
                environmentInfo.serverPort(),
                environmentInfo.javaVersion(),
                environmentInfo.javaVendor(),
                environmentInfo.operatingSystem(),
                environmentInfo.springBootVersion(),
                environmentInfo.aiProvider(),
                environmentInfo.aiModel()
        );
    }
}
