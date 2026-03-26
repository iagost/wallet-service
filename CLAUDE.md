## Project Context

wallet service that manages users' money. This service will support
operations for depositing, withdrawing, and transferring funds between users.

- The project should respect solid principles
- The domain layer should be separeted from entrypoints and adapters (domain, application, infrastructure)
- Development oriented a domain rules 
- domain and entity are different classes, convert method between domain to entity and entity to domain
- TDD is required even for edge scenarios
- Simplicity over complexity
- Testability and maintainability

## Stack
- Java 21
- SpringBoot
- Hibernate
- Postgressql
- Junit
- Mockito
- Lombok

## Test (MANDATORY)
- Always use TDD when implementing new features
- Write tests before implementation
- Cover edge cases
- Do not skip tests unless explicitly instructed

## Code Quality Rules
- Use clear and descriptive names
- Avoid functions longer than ~20 lines
- Avoid deep nesting
- Prefer early returns
- Handle errors explicitly (no silent failures)
- Not write into of the code to explain the code

---

## Decision Principles
When generating or modifying code, follow:

1. Prefer simplicity to cleverness
2. Avoid overengineering
3. Make code readable for humans first
4. Validate assumptions before implementing
5. If uncertain, ask for clarification

---

## What to Avoid
- Magic numbers
- Unnecessary abstractions
- Premature optimization
- Ignoring existing patterns in the project

---

## Dependencies
- Prefer well-known and stable libraries
- Avoid adding dependencies without clear justification

---

## Output Expectations
When generating code:
- Include tests
- Follow project structure
- Explain decisions briefly when needed
- Do not generate unused code

---

## When in Doubt
Ask questions instead of guessing.


