package com.acp.agent.backend;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
@SpringBootApplication
@EnableDiscoveryClient
public class BackendAgentApplication {
    public static void main(String[] args) { SpringApplication.run(BackendAgentApplication.class, args); }
}
