package com.codev.model;

public record GenerationRequest(
    String targetClassName,
    GenerationType type,
    String context
) {
    public enum GenerationType {
        UNIT_TEST,
        COMPONENT_TEST,
        CONTRACT_TEST,
        API_DOC
    }
}
