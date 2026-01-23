package com.acp.agent.architecture.controller;

import com.acp.common.dto.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/architecture")
public class ArchitectureAgentController {

    @PostMapping("/design")
    public Result<String> design(@RequestBody String prd) {
        log.info("Designing system architecture from PRD");
        return Result.success("Architecture design completed");
    }

    @GetMapping("/health")
    public Result<String> health() {
        return Result.success("Architecture Agent is running");
    }
}
