package com.rambabu.ai.mcpserver.dto;

import lombok.Builder;

@Builder
public record EnvironmentStatus(

        String applicationName,

        String applicationVersion,

        String activeProfile,

        String serverPort,

        String javaVersion,

        String javaVendor,

        String operatingSystem,

        String springBootVersion,

        String aiProvider,

        String aiModel

) {
}