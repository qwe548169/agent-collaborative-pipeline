package com.acp.tracing;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Tracing Configuration Service
 *
 * This module provides distributed tracing configuration using Micrometer Tracing
 * and Brave instrumentation. All microservices can use this configuration to
 * enable distributed tracing.
 *
 * Tracing data is collected in-memory by default. To persist and visualize
 * tracing data, integrate with Zipkin or other tracing backends.
 */
@SpringBootApplication
public class TracingApplication {
    public static void main(String[] args) {
        SpringApplication.run(TracingApplication.class, args);
    }
}
