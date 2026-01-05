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
public class CoDevReadmeAgent implements CoDevAgent {

    private final ChatClient chatClient;

    @Value("classpath:/prompts/api-doc-prompt.st")
    private Resource apiDocPromptResource;

    public CoDevReadmeAgent(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @Override
    public GenerationResponse generate(GenerationRequest request) {
        try {
            String sourceCode = CodeGenerationUtil.getSourceCode(request.targetClassName());
            String promptTemplate = new String(apiDocPromptResource.getContentAsByteArray());

            Prompt prompt = new PromptTemplate(promptTemplate).create(Map.of(
                "sourceCode", sourceCode,
                "targetClassName", request.targetClassName(),
                "context", request.context()
            ));

            String generatedCode = chatClient.call(prompt).getResult().getOutput().getContent();
            String filePath = CodeGenerationUtil.saveGeneratedCode(
                GenerationType.API_DOC,
                request.targetClassName(),
                generatedCode
            );

            return new GenerationResponse(
                true,
                generatedCode,
                "Successfully generated readme.io API Documentation for " + request.targetClassName(),
                filePath
            );

        } catch (Exception e) {
            return new GenerationResponse(
                false,
                null,
                "API Documentation Generation failed: " + e.getMessage(),
                null
            );
        }
    }

    @Override
    public GenerationType getType() {
        return GenerationType.API_DOC;
    }
}
