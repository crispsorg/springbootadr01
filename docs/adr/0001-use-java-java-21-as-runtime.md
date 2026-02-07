# 1. Use Java Java 21 as runtime

**Date:** 2026-02-07

**Status:** Accepted

**Deciders:** CRISP Agent (AI-assisted)

## Context and Problem Statement

The project requires a backend API with enterprise requirements.

## Decision

Use Java with Java 21 as the programming language and runtime.

## Rationale

Java 21 provides mature ecosystem, excellent enterprise tooling, strong typing, and long-term support. Virtual threads improve concurrency handling significantly.

## Alternatives Considered

| Alternative | Reason Not Chosen |
|---|---|
| Kotlin | Java has broader enterprise adoption and tooling |
| C# | Java chosen for existing team expertise or JVM requirement |

## Consequences

- Development uses Java language features and idioms
- Team needs Java expertise
- Dependencies managed via Maven/Gradle

## Related

- **Files:** `src/main/java/com/example/springbootadr01/Springbootadr01Application.java`, `src/main/java/com/example/springbootadr01/controller/ItemController.java`, `src/main/java/com/example/springbootadr01/model/Item.java`, `src/main/java/com/example/springbootadr01/service/ItemService.java`, `src/test/java/com/example/springbootadr01/Springbootadr01ApplicationTests.java`

