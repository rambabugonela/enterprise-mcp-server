package com.rambabu.ai.mcpserver.domain;

import com.rambabu.ai.mcpserver.dto.ApplicationState;

import java.time.Instant;

public record ApplicationInfo(

        String applicationName,
        ApplicationState status,
        String version,
        Instant timestamp

) {
}