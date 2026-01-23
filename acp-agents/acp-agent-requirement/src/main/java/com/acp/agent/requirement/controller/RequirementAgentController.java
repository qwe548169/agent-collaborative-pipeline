package com.acp.agent.requirement.controller;

import com.acp.common.dto.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * Requirement Agent Controller
 */
@Slf4j
@RestController
@RequestMapping("/api/requirement")
public class RequirementAgentController {

    @PostMapping("/analyze")
    public Result<String> analyze(@RequestBody String requirement) {
        log.info("Analyzing requirement: {}", requirement);
        // TODO: Implement requirement analysis logic with LLM
        return Result.success("Requirement analysis completed");
    }

    @PostMapping("/generate-prd")
    public Result<String> generatePRD(@RequestBody String analysisResult) {
        log.info("Generating PRD from analysis result");
        // TODO: Implement PRD generation logic
        return Result.success("PRD generated successfully");
    }

    @GetMapping("/health")
    public Result<String> health() {
        return Result.success("Requirement Agent is running");
    }
}
