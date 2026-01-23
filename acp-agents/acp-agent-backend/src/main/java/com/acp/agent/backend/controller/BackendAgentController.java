package com.acp.agent.backend.controller;
import com.acp.common.dto.Result;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/backend")
public class BackendAgentController {
    @PostMapping("/generate-api")
    public Result<String> generateAPI(@RequestBody String spec) { return Result.success("Backend API generated"); }
    @GetMapping("/health")
    public Result<String> health() { return Result.success("Backend Agent is running"); }
}
