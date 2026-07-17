package com.rambabu.ai.mcpserver.service;

import com.rambabu.ai.mcpserver.domain.EnvironmentInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringBootVersion;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EnvironmentService {

    private final Environment environment;

    @Value("${spring.application.name}")
    private String applicationName;

    @Value("${app.version:1.0}")
    private String applicationVersion;

    @Value("${server.port}")
    private String serverPort;

    @Value("${app.ai.provider:Unknown}")
    private String aiProvider;

    @Value("${app.ai.model:Unknown}")
    private String aiModel;

    public EnvironmentInfo environmentStatus() {

        String activeProfile = environment.getActiveProfiles().length > 0
                ? environment.getActiveProfiles()[0]
                : "default";

        return EnvironmentInfo.builder()
                .applicationName(applicationName)
                .applicationVersion(applicationVersion)
                .activeProfile(activeProfile)
                .serverPort(serverPort)
                .javaVersion(System.getProperty("java.version"))
                .javaVendor(System.getProperty("java.vendor"))
                .operatingSystem(System.getProperty("os.name"))
                .springBootVersion(SpringBootVersion.getVersion())
                .aiProvider(aiProvider)
                .aiModel(aiModel)
                .build();
    }
}
