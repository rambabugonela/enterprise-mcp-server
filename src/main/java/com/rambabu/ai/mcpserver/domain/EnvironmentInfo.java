package com.rambabu.ai.mcpserver.domain;

import lombok.Builder;

@Builder
public record EnvironmentInfo(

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