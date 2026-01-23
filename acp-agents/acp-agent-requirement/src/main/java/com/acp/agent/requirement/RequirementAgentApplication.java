package com.acp.agent.requirement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class RequirementAgentApplication {
    public static void main(String[] args) {
        SpringApplication.run(RequirementAgentApplication.class, args);
    }
}
