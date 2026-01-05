# Multi-Agent Architecture Design for CoDev Test Generator

This document details the refactored architecture of the Agentic Test Generation Framework, transforming it from a monolithic service into a modular, specialized multi-agent system. This design adheres to the principles of the Model Context Protocol (MCP) by defining clear roles, context boundaries, and communication protocols for each agent.

## 1. Agent Roles and Specialization

The system is composed of a central **Orchestrator** and four specialized **CoDev Agents**. Each specialized agent is responsible for a single, high-level task, ensuring modularity and maintainability.

| Agent Name | Role | Core Responsibility | MCP Context Focus |
| :--- | :--- | :--- | :--- |
| **\`CoDevOrchestrator\`** | Router / Manager | Receives the initial request, identifies the required specialized agent based on the \`GenerationType\`, and forwards the request. | Manages the overall workflow and final response assembly. |
| **\`CoDevUnitAgent\`** | Unit Test Generator | Generates isolated JUnit 5 tests using Mockito for mocking dependencies. | Focuses on the **source code** of a single class and its dependencies. |
| **\`CoDevComponentAgent\`** | Component Test Generator | Generates Spring Boot integration tests using MockMvc, simulating the full application context. | Focuses on the **application configuration** and the target controller/service code. |
| **\`CoDevContractAgent\`** | Contract Test Generator | Generates Groovy contract files for Spring Cloud Contract, defining API expectations. | Focuses on the **API specification** (paths, methods, request/response structure). |
| **\`CoDevReadmeAgent\`** | Documentation Agent | Generates API documentation in Markdown format, tailored for readme.io's MCP Servers. | Focuses on the **API endpoints** and their functional description for external consumption. |

## 2. Communication and Context Flow (MCP Principles)

The system's communication is based on a standardized \`GenerationRequest\` and \`GenerationResponse\` model, aligning with MCP's goal of structured interaction.

### A. Request Flow

1.  **IDE/Client Request:** The IDE sends a \`GenerationRequest\` to the \`AgentController\` endpoint (\`/api/v1/generate\`).
2.  **Orchestration:** The \`AgentController\` passes the request to the \`CoDevOrchestrator\`.
3.  **Routing:** The \`CoDevOrchestrator\` inspects the \`GenerationType\` field of the request and routes it to the appropriate specialized agent (e.g., \`UNIT_TEST\` goes to \`CoDevUnitAgent\`).
4.  **Context Injection:** The specialized agent uses the \`targetClassName\` to retrieve the necessary source code and project context (e.g., dependencies, existing tests) before invoking the underlying Spring AI \`ChatClient\` with the specific prompt.

### B. Context Protocol (MCP) Implementation

The use of Spring AI's \`ChatClient\` with structured prompts and function calling (tools) serves as the core MCP implementation.

*   **Tool Definition:** Each specialized agent is conceptually a "tool" that the Orchestrator can call.
*   **Context:** The \`targetClassName\` and the retrieved source code/project configuration form the **Model Context** that is passed to the LLM via the prompt.
*   **Structured Output:** The agents are instructed to return only the generated code block, ensuring a clean, structured output that can be easily saved to a file.

## 3. Implementation Details

*   **Interfaces:** A base interface, \`CoDevAgent\`, will be defined, which all specialized agents will implement.
*   **Dependency Injection:** Spring's dependency injection will be used to manage the agents and inject the \`ChatClient\` into each one.
*   **File Management:** Each agent will be responsible for saving its generated artifact to the correct location within the project structure (e.g., \`CoDevContractAgent\` saves to \`src/test/resources/contracts/\`).
