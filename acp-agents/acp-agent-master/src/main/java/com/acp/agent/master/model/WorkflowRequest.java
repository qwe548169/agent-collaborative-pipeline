package com.acp.agent.master.model;

import lombok.Data;

import java.util.Map;

/**
 * Workflow Request
 *
 * 工作流请求模型
 */
@Data
public class WorkflowRequest {
    /**
     * 项目名称
     */
    private String projectName;

    /**
     * 项目描述
     */
    private String projectDescription;

    /**
     * 需求文档或需求描述
     */
    private String requirements;

    /**
     * 技术栈偏好
     */
    private Map<String, String> techStack;

    /**
     * 是否跳过某些阶段
     * 例如：skipTesting=true 表示跳过测试阶段
     */
    private Map<String, Boolean> skipStages;

    /**
     * 额外配置参数
     */
    private Map<String, Object> additionalConfig;
}
