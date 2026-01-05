package com.codev.service;

import com.codev.model.GenerationRequest;
import com.codev.model.GenerationRequest.GenerationType;
import com.codev.model.GenerationResponse;
import com.codev.util.CodeGenerationUtil;
import org.springframework.ai.chat.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class CoDevComponentAgent implements CoDevAgent {

    private final ChatClient chatClient;

    @Value("classpath:/prompts/component-test-prompt.st")
    private Resource componentTestPromptResource;

    public CoDevComponentAgent(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @Override
    public GenerationResponse generate(GenerationRequest request) {
        try {
            String sourceCode = CodeGenerationUtil.getSourceCode(request.targetClassName());
            String promptTemplate = new String(componentTestPromptResource.getContentAsByteArray());

            Prompt prompt = new PromptTemplate(promptTemplate).create(Map.of(
                "sourceCode", sourceCode,
                "targetClassName", request.targetClassName(),
                "context", request.context()
            ));

            String generatedCode = chatClient.call(prompt).getResult().getOutput().getContent();
            String filePath = CodeGenerationUtil.saveGeneratedCode(
                GenerationType.COMPONENT_TEST,
                request.targetClassName(),
                generatedCode
            );

            return new GenerationResponse(
                true,
                generatedCode,
                "Successfully generated Component/Integration Test for " + request.targetClassName(),
                filePath
            );

        } catch (Exception e) {
            return new GenerationResponse(
                false,
                null,
                "Component Test Generation failed: " + e.getMessage(),
                null
            );
        }
    }

    @Override
    public GenerationType getType() {
        return GenerationType.COMPONENT_TEST;
    }
}
