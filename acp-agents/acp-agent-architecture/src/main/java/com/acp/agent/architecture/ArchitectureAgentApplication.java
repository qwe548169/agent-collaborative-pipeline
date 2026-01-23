package com.acp.agent.architecture;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class ArchitectureAgentApplication {
    public static void main(String[] args) {
        SpringApplication.run(ArchitectureAgentApplication.class, args);
    }
}
