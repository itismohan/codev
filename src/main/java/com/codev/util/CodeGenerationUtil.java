package com.codev.util;

import com.codev.model.GenerationRequest.GenerationType;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class CodeGenerationUtil {

    private static final String PROJECT_ROOT = "agentic-test-generator";

    /**
     * Reads the source code for a given fully qualified class name.
     * @param className The fully qualified class name (e.g., com.codev.controller.GreetingController).
     * @return The source code as a String.
     * @throws IOException if the file cannot be read.
     */
    public static String getSourceCode(String className) throws IOException {
        String path = "src/main/java/" + className.replace('.', '/') + ".java";
        Path filePath = Paths.get(PROJECT_ROOT, path);
        if (Files.exists(filePath)) {
            return Files.readString(filePath);
        }
        // Fallback for demonstration: return a placeholder if the file is not found
        return String.format("// Source code for %s not found. Assuming it's a known class.", className);
    }

    /**
     * Saves the generated code to the appropriate file path based on the generation type.
     * @param type The type of generation (UNIT_TEST, CONTRACT_TEST, etc.).
     * @param className The target class name.
     * @param code The generated code content.
     * @return The absolute path to the saved file.
     * @throws IOException if the file cannot be written.
     */
    public static String saveGeneratedCode(GenerationType type, String className, String code) throws IOException {
        String baseDir;
        String fileName;
        String simpleClassName = className.substring(className.lastIndexOf('.') + 1);

        switch (type) {
            case UNIT_TEST:
                fileName = simpleClassName + "Test.java";
                baseDir = PROJECT_ROOT + "/src/test/java/com/codev/unit/";
                break;
            case COMPONENT_TEST:
                fileName = simpleClassName + "IntegrationTest.java";
                baseDir = PROJECT_ROOT + "/src/test/java/com/codev/component/";
                break;
            case CONTRACT_TEST:
                fileName = simpleClassName + "Contract.groovy";
                baseDir = PROJECT_ROOT + "/src/test/resources/contracts/";
                break;
            case API_DOC:
                fileName = simpleClassName.toLowerCase() + "-api-documentation.md";
                baseDir = PROJECT_ROOT + "/docs/";
                break;
            default:
                fileName = "generated-code.txt";
                baseDir = PROJECT_ROOT + "/generated/";
        }

        Path dirPath = Paths.get(baseDir);
        Files.createDirectories(dirPath);
        Path filePath = dirPath.resolve(fileName);
        Files.writeString(filePath, code);
        return filePath.toString();
    }
}
