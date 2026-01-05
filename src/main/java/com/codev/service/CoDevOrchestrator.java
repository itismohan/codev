package com.codev.service;

import com.codev.model.GenerationRequest;
import com.codev.model.GenerationResponse;

/**
 * The central service responsible for routing generation requests to the appropriate
 * specialized CoDevAgent based on the GenerationType.
 */
public interface CoDevOrchestrator {

    /**
     * Receives a request and delegates the generation task to a specialized agent.
     * @param request The request containing the target class and generation type.
     * @return The response containing the generated code and status.
     */
    GenerationResponse orchestrate(GenerationRequest request);
}
