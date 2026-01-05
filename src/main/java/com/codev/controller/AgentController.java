package com.codev.controller;

import com.codev.model.GenerationRequest;
import com.codev.model.GenerationResponse;
import com.codev.service.CoDevOrchestrator;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AgentController {

    private final CoDevOrchestrator orchestrator;

    public AgentController(CoDevOrchestrator orchestrator) {
        this.orchestrator = orchestrator;
    }

    @PostMapping("/api/v1/generate")
    public GenerationResponse generate(@RequestBody GenerationRequest request) {
        return orchestrator.orchestrate(request);
    }
}
