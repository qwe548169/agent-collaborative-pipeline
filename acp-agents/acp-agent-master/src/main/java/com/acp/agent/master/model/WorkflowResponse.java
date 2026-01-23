package com.acp.agent.master.model;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * Workflow Response
 *
 * 工作流响应模型
 */
@Data
public class WorkflowResponse {
    /**
     * 工作流ID
     */
    private String workflowId;

    /**
     * 项目名称
     */
    private String projectName;

    /**
     * 工作流状态
     * PENDING, RUNNING, COMPLETED, FAILED, CANCELLED
     */
    private String status;

    /**
     * 当前执行阶段
     */
    private String currentStage;

    /**
     * 已完成的阶段列表
     */
    private List<String> completedStages;

    /**
     * 各阶段执行结果
     */
    private Map<String, StageResult> stageResults;

    /**
     * 开始时间
     */
    private LocalDateTime startTime;

    /**
     * 结束时间
     */
    private LocalDateTime endTime;

    /**
     * 错误信息（如果失败）
     */
    private String errorMessage;

    /**
     * 执行进度（0-100）
     */
    private Integer progress;

    @Data
    public static class StageResult {
        private String stageName;
        private String status;
        private String agentName;
        private Object result;
        private LocalDateTime startTime;
        private LocalDateTime endTime;
        private String errorMessage;
    }
}
