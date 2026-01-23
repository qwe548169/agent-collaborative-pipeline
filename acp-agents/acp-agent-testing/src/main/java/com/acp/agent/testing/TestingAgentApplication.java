package com.acp.agent.testing;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
@SpringBootApplication
@EnableDiscoveryClient
public class TestingAgentApplication {
    public static void main(String[] args) { SpringApplication.run(TestingAgentApplication.class, args); }
}
