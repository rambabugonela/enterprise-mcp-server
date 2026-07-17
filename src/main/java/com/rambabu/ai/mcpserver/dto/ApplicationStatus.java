package com.rambabu.ai.mcpserver.dto;

import java.time.Instant;

public record ApplicationStatus(
        String applicationName,
        ApplicationState status,
        String version,
        Instant timestamp
) {}
