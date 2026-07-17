package com.rambabu.ai.mcpserver.tools;

import com.rambabu.ai.mcpserver.dto.DatabaseStatus;
import com.rambabu.ai.mcpserver.mapper.DatabaseMapper;
import com.rambabu.ai.mcpserver.service.DatabaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
public class DatabaseTool {

    private final DatabaseService databaseService;
    private final DatabaseMapper databaseMapper;

    @Tool(description = "Returns the live PostgreSQL database status including product name, version, active connections, idle connections, total connections and connection pool statistics.")
    public DatabaseStatus databaseStatus() {

        return databaseMapper.toDatabaseStatus(
                databaseService.databaseStatus());

    }
}
