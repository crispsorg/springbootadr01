# 3. Use JUnit 5 for testing

**Date:** 2026-02-07

**Status:** Accepted

**Deciders:** CRISP Agent (AI-assisted)

## Context and Problem Statement

We need a testing framework for unit and integration tests to ensure code quality and prevent regressions.

## Decision

Use JUnit 5 as the testing framework.

## Rationale

JUnit 5 is the standard Java testing framework with improved annotations and extension model.

## Alternatives Considered

| Alternative | Reason Not Chosen |
|---|---|
| TestNG | JUnit 5 has better IDE integration and community support |

## Consequences

- Tests follow framework conventions
- CI/CD pipeline runs tests on every commit
- Code coverage reports generated during builds

## Related

- **Files:** `src/test/java`, `src/test/java/com/example/springbootadr01/Springbootadr01ApplicationTests.java`, `src/test/java/com/example/springbootadr01/ItemControllerTests.java`

