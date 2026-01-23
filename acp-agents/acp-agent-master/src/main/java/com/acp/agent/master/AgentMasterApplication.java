package com.acp.agent.master;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Agent Master Application
 *
 * 智能体主控服务 - 负责协调和编排所有智能体的工作流程
 *
 * 核心职责：
 * 1. 任务分发：将用户需求分解并分配给相应的智能体
 * 2. 流程编排：协调多个智能体按照正确的顺序执行任务
 * 3. 状态监控：实时监控各智能体的执行状态和健康状况
 * 4. 结果聚合：收集各智能体的执行结果并进行整合
 * 5. 异常处理：处理智能体执行过程中的异常和失败情况
 *
 * 端口：9100
 */
@SpringBootApplication
@EnableFeignClients
public class AgentMasterApplication {
    public static void main(String[] args) {
        SpringApplication.run(AgentMasterApplication.class, args);
    }
}
