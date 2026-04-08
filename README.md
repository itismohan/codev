# P.A.C.T: Platform for API, Contracts & Testing

This project has been refactored into a robust, modular **Multi-Agent System** for Spring Boot/Gradle applications. It leverages the principles of the **Model Context Protocol (MCP)** to specialize agents for distinct tasks: **Unit Tests**, **Component/Integration Tests**, **Contract Tests**, and **API Documentation**.

The framework is structured as a standalone Spring Boot service that can be integrated into an IDE or CI/CD pipeline via a simple REST API.

## 1. Core Technologies and Multi-Agent Structure

The system is managed by a central **PactOrchestrator** which routes requests to specialized **Pact Agents**.

| Agent Name | Specialization | Core Responsibility | MCP Context Focus |
| :--- | :--- | :--- | :--- |
| **\`PactOrchestrator\`** | Router / Manager | Routes requests to the correct specialized agent based on the \`GenerationType\`. | Workflow and Response Assembly. |
| **\`PactUnitAgent\`** | Unit Test Generator | Generates isolated JUnit 5 tests using Mockito. | Source Code of a single class. |
| **\`PactComponentAgent\`** | Component Test Generator | Generates Spring Boot integration tests using MockMvc. | Application Configuration and Controller Code. |
| **\`PactContractAgent\`** | Contract Test Generator | Generates Groovy contracts for Spring Cloud Contract. | API Specification (paths, methods, request/response). |
| **\`PactReadmeAgent\`** | Documentation Agent | Generates API documentation in Markdown, tailored for **readme.io's MCP Servers**. | API Endpoints and Functional Description. |

## 2. Usage and Integration

The agent service exposes a single REST endpoint for all generation tasks:

\`POST /api/v1/generate\`

The request body is a JSON object of type \`GenerationRequest\`:

\`\`\`json
{
  "targetClassName": "com.pact.controller.GreetingController",
  "type": "UNIT_TEST", // or COMPONENT_TEST, CONTRACT_TEST, API_DOC
  "context": "Any specific instructions for the AI agent."
}
\`\`\`

The response will contain the generated code and the suggested file path for saving.

For detailed instructions on integrating this service with your IDE, please refer to the [IDE Integration Guide](docs/IDE_INTEGRATION_GUIDE.md).

## 3. Setting up Spring AI (MCP)

This framework relies on a configured Spring AI \`ChatClient\`. You must provide your API key for the underlying LLM (e.g., OpenAI, Gemini, etc.) in \`src/main/resources/application.properties\`:

\`\`\`properties
# Example for OpenAI
spring.ai.openai.api-key=YOUR_OPENAI_API_KEY
# You may need to configure the model and base URL depending on your MCP server setup
# spring.ai.openai.base-url=http://your-mcp-server-url/v1
\`\`\`

## 4. Contract Testing with Spring Cloud Contract

The framework is pre-configured to use Spring Cloud Contract. When the \`PactContractAgent\` generates a contract file (e.g., \`src/test/resources/contracts/...\`), you can run the build to generate the corresponding test stubs:

\`\`\`bash
./gradlew build
\`\`\`

This will automatically compile the Groovy contract into a JUnit test class, ensuring your API adheres to the defined contract.
