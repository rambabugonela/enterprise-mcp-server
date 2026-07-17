package com.rambabu.ai.mcpserver.domain;

public record DatabaseInfo(
        String databaseProduct,
        String databaseVersion,
        boolean healthy,
        int activeConnections,
        int idleConnections,
        int totalConnections,
        int maxPoolSize
) {}
