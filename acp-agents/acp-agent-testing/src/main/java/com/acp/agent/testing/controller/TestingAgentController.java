package com.acp.agent.testing.controller;
import com.acp.common.dto.Result;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/testing")
public class TestingAgentController {
    @PostMapping("/generate-tests")
    public Result<String> generateTests(@RequestBody String code) { return Result.success("Test cases generated"); }
    @GetMapping("/health")
    public Result<String> health() { return Result.success("Testing Agent is running"); }
}
