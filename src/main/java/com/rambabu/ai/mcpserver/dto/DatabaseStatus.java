package com.rambabu.ai.mcpserver.dto;

public record DatabaseStatus (
        String databaseProduct,
         String databaseVersion,
         boolean healthy,
         int activeConnections,
         int idleConnections,
         int totalConnections,
         int maxPoolSize
) {}