package com.rambabu.ai.mcpserver.mapper;

import com.rambabu.ai.mcpserver.domain.DatabaseInfo;
import com.rambabu.ai.mcpserver.dto.DatabaseStatus;

public interface DatabaseMapper {

    DatabaseStatus toDatabaseStatus(DatabaseInfo databaseInfo);
}
