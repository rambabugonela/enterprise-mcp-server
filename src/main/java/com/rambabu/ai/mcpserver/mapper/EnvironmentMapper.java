package com.rambabu.ai.mcpserver.mapper;

import com.rambabu.ai.mcpserver.domain.EnvironmentInfo;
import com.rambabu.ai.mcpserver.dto.EnvironmentStatus;
import org.springframework.stereotype.Component;

public interface EnvironmentMapper {

    EnvironmentStatus toEnvironmentStatus(EnvironmentInfo environmentInfo);
}
