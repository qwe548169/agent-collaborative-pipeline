package com.acp.agent.frontend.controller;
import com.acp.common.dto.Result;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/frontend")
public class FrontendAgentController {
    @PostMapping("/generate-ui")
    public Result<String> generateUI(@RequestBody String design) {
        return Result.success("Frontend UI generated");
    }
    @GetMapping("/health")
    public Result<String> health() {
        return Result.success("Frontend Agent is running");
    }
}
