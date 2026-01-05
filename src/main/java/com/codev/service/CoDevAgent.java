package com.codev.service;

import com.codev.model.GenerationRequest;
import com.codev.model.GenerationResponse;
import com.codev.model.GenerationRequest.GenerationType;

/**
 * Base interface for all specialized CoDev Agents.
 * Each agent is responsible for a specific generation task.
 */
public interface CoDevAgent {

    /**
     * Executes the generation task for the specific agent type.
     * @param request The request containing the target class and context.
     * @return The response containing the generated code and status.
     */
    GenerationResponse generate(GenerationRequest request);

    /**
     * Returns the GenerationType this agent specializes in.
     * This is used by the CoDevOrchestrator for routing.
     * @return The specialized GenerationType.
     */
    GenerationType getType();
}
