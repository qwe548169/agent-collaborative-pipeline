# Agent Collaborative Pipeline

A multi-agent collaborative pipeline system built with Java 21 and Spring Boot.

## Project Structure

```
agent-collaborative-pipeline/
├── acp-infrastructure/        # Infrastructure Layer
│   └── Database, messaging, caching, external services
├── acp-core-services/         # Core Business Services Layer
│   └── Workflow orchestration, task management, state management
└── acp-agents/                # Intelligent Agents Layer
    └── Agent implementations, LLM integration, tool execution
```

## Technology Stack

- Java 21
- Spring Boot 3.2.1
- Maven
- Lombok

## Build

```bash
mvn clean install
```

## Module Dependencies

- `acp-infrastructure`: Base infrastructure module (no dependencies)
- `acp-core-services`: Depends on `acp-infrastructure`
- `acp-agents`: Depends on `acp-infrastructure` and `acp-core-services`
