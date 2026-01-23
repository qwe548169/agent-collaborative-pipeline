package com.acp.agent.master.controller;

import com.acp.agent.master.model.WorkflowRequest;
import com.acp.agent.master.model.WorkflowResponse;
import com.acp.agent.master.service.WorkflowOrchestrationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Agent Master Controller
 *
 * 智能体主控API接口
 * 提供工作流编排和任务协调的REST接口
 */
@Slf4j
@RestController
@RequestMapping("/api/master")
@RequiredArgsConstructor
public class AgentMasterController {

    private final WorkflowOrchestrationService orchestrationService;

    /**
     * 启动完整的开发工作流
     * 从需求分析到部署的全流程自动化
     */
    @PostMapping("/workflow/start")
    public ResponseEntity<WorkflowResponse> startWorkflow(@RequestBody WorkflowRequest request) {
        log.info("Starting workflow for project: {}", request.getProjectName());
        WorkflowResponse response = orchestrationService.executeWorkflow(request);
        return ResponseEntity.ok(response);
    }

    /**
     * 查询工作流执行状态
     */
    @GetMapping("/workflow/{workflowId}/status")
    public ResponseEntity<WorkflowResponse> getWorkflowStatus(@PathVariable String workflowId) {
        log.info("Querying workflow status: {}", workflowId);
        WorkflowResponse response = orchestrationService.getWorkflowStatus(workflowId);
        return ResponseEntity.ok(response);
    }

    /**
     * 健康检查
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Agent Master is running");
    }
}
