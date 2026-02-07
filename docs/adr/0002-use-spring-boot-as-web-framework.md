# 2. Use Spring Boot as web framework

**Date:** 2026-02-07

**Status:** Accepted

**Deciders:** CRISP Agent (AI-assisted)

## Context and Problem Statement

We need a Java web framework for enterprise API development.

## Decision

Use Spring Boot as the web framework for the REST API.

## Rationale

Spring Boot is the industry standard for Java applications. It provides auto-configuration, dependency injection, and extensive enterprise integrations.

## Alternatives Considered

| Alternative | Reason Not Chosen |
|---|---|
| Quarkus | Spring Boot has larger ecosystem and more enterprise patterns |
| Micronaut | Spring Boot has better documentation and community |

## Consequences

- API follows framework conventions and patterns
- Route definitions use framework-specific syntax
- Middleware pipeline follows framework architecture

## Related

- **Files:** `src/main/java`, `src/main/java/com/example/springbootadr01/Springbootadr01Application.java`, `src/main/java/com/example/springbootadr01/controller/ItemController.java`

