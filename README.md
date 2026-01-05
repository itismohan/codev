# Agentic Test Generation Framework for Spring Boot (Multi-Agent Architecture)

This project has been refactored into a robust, modular **Multi-Agent System** for Spring Boot/Gradle applications. It leverages the principles of the **Model Context Protocol (MCP)** to specialize agents for distinct tasks: **Unit Tests**, **Component/Integration Tests**, **Contract Tests**, and **API Documentation**.

The framework is structured as a standalone Spring Boot service that can be integrated into an IDE or CI/CD pipeline via a simple REST API.

## 1. Core Technologies and Multi-Agent Structure

The system is managed by a central **CoDevOrchestrator** which routes requests to specialized **CoDev Agents**.

| Agent Name | Specialization | Core Responsibility | MCP Context Focus |
| :--- | :--- | :--- | :--- |
| **\`CoDevOrchestrator\`** | Router / Manager | Routes requests to the correct specialized agent based on the \`GenerationType\`. | Workflow and Response Assembly. |
| **\`CoDevUnitAgent\`** | Unit Test Generator | Generates isolated JUnit 5 tests using Mockito. | Source Code of a single class. |
| **\`CoDevComponentAgent\`** | Component Test Generator | Generates Spring Boot integration tests using MockMvc. | Application Configuration and Controller Code. |
| **\`CoDevContractAgent\`** | Contract Test Generator | Generates Groovy contracts for Spring Cloud Contract. | API Specification (paths, methods, request/response). |
| **\`CoDevReadmeAgent\`** | Documentation Agent | Generates API documentation in Markdown, tailored for **readme.io's MCP Servers**. | API Endpoints and Functional Description. |

## 2. Project Structure

The key components of the agent framework are:

| Path | Description |
| :--- | :--- |
| \`src/main/java/.../service/CoDevOrchestratorImpl.java\` | The central router that delegates tasks to specialized agents. |
| \`src/main/java/.../service/CoDev*Agent.java\` | The dedicated, specialized agents for each generation task. |
| \`src/main/java/.../util/CodeGenerationUtil.java\` | Utility for reading source code and saving generated artifacts. |
| \`src/main/resources/prompts/\` | Contains the prompt templates (\`.st\` files) that guide the AI for each agent's task. |
| \`src/test/java/...\` | Contains sample generated tests (Unit, Component) and the \`BaseTestClass\` for contracts. |
| \`src/test/resources/contracts/\` | Location for generated Groovy contract files for Spring Cloud Contract. |
| \`docs/\` | Contains the IDE integration guide and the multi-agent design document. |

## 3. Usage and Integration

The agent service exposes a single REST endpoint for all generation tasks:

\`POST /api/v1/generate\`

The request body is a JSON object of type \`GenerationRequest\`:

\`\`\`json
{
  "targetClassName": "com.codev.controller.GreetingController",
  "type": "UNIT_TEST", // or COMPONENT_TEST, CONTRACT_TEST, API_DOC
  "context": "Any specific instructions for the AI agent."
}
\`\`\`

The response will contain the generated code and the suggested file path for saving.

For detailed instructions on integrating this service with your IDE, please refer to the [IDE Integration Guide](docs/IDE_INTEGRATION_GUIDE.md).

## 4. Setting up Spring AI (MCP)

This framework relies on a configured Spring AI \`ChatClient\`. You must provide your API key for the underlying LLM (e.g., OpenAI, Gemini, etc.) in \`src/main/resources/application.properties\`:

\`\`\`properties
# Example for OpenAI
spring.ai.openai.api-key=YOUR_OPENAI_API_KEY
# You may need to configure the model and base URL depending on your MCP server setup
# spring.ai.openai.base-url=http://your-mcp-server-url/v1
\`\`\`

## 5. Contract Testing with Spring Cloud Contract

The framework is pre-configured to use Spring Cloud Contract. When the \`CoDevContractAgent\` generates a contract file (e.g., \`src/test/resources/contracts/...\`), you can run the build to generate the corresponding test stubs:

\`\`\`bash
./gradlew build
\`\`\`

This will automatically compile the Groovy contract into a JUnit test class, ensuring your API adheres to the defined contract.
