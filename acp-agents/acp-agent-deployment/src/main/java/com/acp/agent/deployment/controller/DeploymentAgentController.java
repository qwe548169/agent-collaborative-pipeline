package com.acp.agent.deployment.controller;
import com.acp.common.dto.Result;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/deployment")
public class DeploymentAgentController {
    @PostMapping("/generate-config")
    public Result<String> generateConfig(@RequestBody String project) { return Result.success("Deployment config generated"); }
    @GetMapping("/health")
    public Result<String> health() { return Result.success("Deployment Agent is running"); }
}
