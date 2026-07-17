package com.rambabu.ai.mcpserver.mapper;

import com.rambabu.ai.mcpserver.domain.ApplicationInfo;
import com.rambabu.ai.mcpserver.dto.ApplicationStatus;

public interface ApplicationMapper {

    ApplicationStatus toApplicationStatus(ApplicationInfo applicationInfo);

}