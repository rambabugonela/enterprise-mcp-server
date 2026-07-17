package com.rambabu.ai.mcpserver.mapper;

import com.rambabu.ai.mcpserver.domain.DatabaseInfo;
import com.rambabu.ai.mcpserver.dto.DatabaseStatus;
import org.springframework.stereotype.Component;


@Component
public class DefaultDatabaseMapper implements DatabaseMapper{
    @Override
    public DatabaseStatus toDatabaseStatus(DatabaseInfo databaseInfo) {
        return new DatabaseStatus(
                databaseInfo.databaseProduct(),
                databaseInfo.databaseVersion(),
                databaseInfo.healthy(),
                databaseInfo.activeConnections(),
                databaseInfo.idleConnections(),
                databaseInfo.totalConnections(),
                databaseInfo.maxPoolSize()
        );
    }
}
