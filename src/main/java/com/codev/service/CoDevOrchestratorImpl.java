package com.codev.service;

import com.codev.model.GenerationRequest;
import com.codev.model.GenerationResponse;
import com.codev.model.GenerationRequest.GenerationType;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class CoDevOrchestratorImpl implements CoDevOrchestrator {

    private final Map<GenerationType, CoDevAgent> agents;

    // Spring will automatically inject all beans that implement CoDevAgent
    public CoDevOrchestratorImpl(Map<GenerationType, CoDevAgent> agents) {
        this.agents = agents;
    }

    @Override
    public GenerationResponse orchestrate(GenerationRequest request) {
        GenerationType type = request.type();
        CoDevAgent agent = agents.get(type);

        if (agent == null) {
            return new GenerationResponse(
                false,
                null,
                "No specialized agent found for generation type: " + type,
                null
            );
        }

        return agent.generate(request);
    }
}
