package com.codev.model;

public record GenerationResponse(
    boolean success,
    String generatedCode,
    String message,
    String filePath
) {}
