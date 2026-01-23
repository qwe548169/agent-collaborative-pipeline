package com.acp.agent.data.controller;
import com.acp.common.dto.Result;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/data")
public class DataAgentController {
    @PostMapping("/design-model")
    public Result<String> designModel(@RequestBody String requirements) { return Result.success("Data model designed"); }
    @GetMapping("/health")
    public Result<String> health() { return Result.success("Data Agent is running"); }
}
