package com.acp.agent.master.service;

import com.acp.agent.master.model.WorkflowRequest;
import com.acp.agent.master.model.WorkflowResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Workflow Orchestration Service
 *
 * 工作流编排服务
 * 负责协调各个智能体按照正确的顺序执行任务
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class WorkflowOrchestrationService {

    // 存储工作流状态（生产环境应使用数据库或Redis）
    private final Map<String, WorkflowResponse> workflowStore = new ConcurrentHashMap<>();

    /**
     * 执行完整的开发工作流
     */
    public WorkflowResponse executeWorkflow(WorkflowRequest request) {
        String workflowId = UUID.randomUUID().toString();
        log.info("Creating workflow {} for project: {}", workflowId, request.getProjectName());

        // 创建工作流响应对象
        WorkflowResponse response = new WorkflowResponse();
        response.setWorkflowId(workflowId);
        response.setProjectName(request.getProjectName());
        response.setStatus("RUNNING");
        response.setStartTime(LocalDateTime.now());
        response.setCompletedStages(new ArrayList<>());
        response.setStageResults(new HashMap<>());
        response.setProgress(0);

        // 保存工作流状态
        workflowStore.put(workflowId, response);

        // 异步执行工作流（这里简化为同步演示）
        executeWorkflowStages(workflowId, request);

        return response;
    }

    /**
     * 执行工作流各个阶段
     */
    private void executeWorkflowStages(String workflowId, WorkflowRequest request) {
        WorkflowResponse response = workflowStore.get(workflowId);

        try {
            // 定义工作流阶段
            List<String> stages = Arrays.asList(
                "REQUIREMENT_ANALYSIS",
                "ARCHITECTURE_DESIGN",
                "FRONTEND_DEVELOPMENT",
                "BACKEND_DEVELOPMENT",
                "DATA_LAYER_DEVELOPMENT",
                "TESTING",
                "DEPLOYMENT"
            );

            int totalStages = stages.size();
            int completedCount = 0;

            for (String stage : stages) {
                // 检查是否跳过该阶段
                if (shouldSkipStage(request, stage)) {
                    log.info("Skipping stage: {}", stage);
                    continue;
                }

                response.setCurrentStage(stage);
                log.info("Executing stage: {}", stage);

                // 执行阶段任务
                WorkflowResponse.StageResult stageResult = executeStage(stage, request);
                response.getStageResults().put(stage, stageResult);
                response.getCompletedStages().add(stage);

                completedCount++;
                response.setProgress((completedCount * 100) / totalStages);
            }

            // 工作流完成
            response.setStatus("COMPLETED");
            response.setEndTime(LocalDateTime.now());
            response.setProgress(100);
            log.info("Workflow {} completed successfully", workflowId);

        } catch (Exception e) {
            log.error("Workflow {} failed: {}", workflowId, e.getMessage(), e);
            response.setStatus("FAILED");
            response.setErrorMessage(e.getMessage());
            response.setEndTime(LocalDateTime.now());
        }
    }

    /**
     * 执行单个阶段
     */
    private WorkflowResponse.StageResult executeStage(String stage, WorkflowRequest request) {
        WorkflowResponse.StageResult result = new WorkflowResponse.StageResult();
        result.setStageName(stage);
        result.setStartTime(LocalDateTime.now());
        result.setStatus("RUNNING");

        try {
            // 根据阶段调用相应的智能体
            String agentName = getAgentForStage(stage);
            result.setAgentName(agentName);

            // TODO: 实际调用智能体服务（通过Feign Client）
            // 这里暂时模拟执行
            log.info("Calling agent {} for stage {}", agentName, stage);
            Thread.sleep(1000); // 模拟执行时间

            result.setStatus("COMPLETED");
            result.setResult(Map.of("message", stage + " completed successfully"));

        } catch (Exception e) {
            log.error("Stage {} failed: {}", stage, e.getMessage(), e);
            result.setStatus("FAILED");
            result.setErrorMessage(e.getMessage());
            throw new RuntimeException("Stage execution failed: " + stage, e);
        } finally {
            result.setEndTime(LocalDateTime.now());
        }

        return result;
    }

    /**
     * 获取阶段对应的智能体名称
     */
    private String getAgentForStage(String stage) {
        return switch (stage) {
            case "REQUIREMENT_ANALYSIS" -> "acp-agent-requirement";
            case "ARCHITECTURE_DESIGN" -> "acp-agent-architecture";
            case "FRONTEND_DEVELOPMENT" -> "acp-agent-frontend";
            case "BACKEND_DEVELOPMENT" -> "acp-agent-backend";
            case "DATA_LAYER_DEVELOPMENT" -> "acp-agent-data";
            case "TESTING" -> "acp-agent-testing";
            case "DEPLOYMENT" -> "acp-agent-deployment";
            default -> throw new IllegalArgumentException("Unknown stage: " + stage);
        };
    }

    /**
     * 判断是否跳过某个阶段
     */
    private boolean shouldSkipStage(WorkflowRequest request, String stage) {
        if (request.getSkipStages() == null) {
            return false;
        }
        return request.getSkipStages().getOrDefault(stage, false);
    }

    /**
     * 查询工作流状态
     */
    public WorkflowResponse getWorkflowStatus(String workflowId) {
        WorkflowResponse response = workflowStore.get(workflowId);
        if (response == null) {
            throw new IllegalArgumentException("Workflow not found: " + workflowId);
        }
        return response;
    }
}
