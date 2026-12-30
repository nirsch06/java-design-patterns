# Java Design Patterns

A small Java library that shows three classic design patterns, **Factory**, **Decorator** and **Singleton**, working together in one program.

The library has simple math, text and collection functions. The interesting part is how it is built:
logging and caching were added **without changing** the original classes.

## How the patterns work together

```mermaid
flowchart LR
    App -->|asks for a service| Factory[OperationsFactory]
    Factory -->|creates| Logging[LoggingMathOperations]
    Logging -->|wraps| Caching[CachingMathOperations]
    Caching -->|wraps| Basic[BasicMathOperations]
    Logging -->|writes to| Logger[OperationLogger]
```

| Pattern | Where | What it does here |
|---------|-------|-------------------|
| Factory | `OperationsFactory` | Creates the services and wraps them in the right order, so `App` doesn't need to know the concrete classes |
| Decorator | `LoggingMathOperations`, `CachingMathOperations` and more | Adds logging and caching around a service with the same interface |
| Singleton | `OperationLogger` | Keeps one shared log of every operation |

`App` is also a simple **Facade**: one class that gives access to all the services. The code follows the SOLID principles.

## UML diagrams

The [`uml`](uml) folder has the class, sequence, state and use case diagrams.
They show the design before the Factory, Decorator and Singleton classes were added.

## Example

`./gradlew run` prints the results and then the shared log:

```text
=== Decorator: caching ===
factorial(10) 1st call = 3628800  (computed)
factorial(10) 2nd call = 3628800  (served from cache)
```

## How to run

You need Java 21. Gradle is included.

```bash
./gradlew run     # run the demo
./gradlew test    # run the tests
```

On Windows, use `gradlew.bat` instead of `./gradlew`.

## What is not perfect yet

- The 9 tests check the functions, but the logging, the caching and the factory don't have their own tests.
- The log and the cache have no size limit.

## Credits

This project started as an exercise in an Object-Oriented Design course.

- **Original functions and test example:** from the course exercise
- **First version and unit tests:** Ofek Marko ([ofekma12](https://github.com/ofekma12))
- **SOLID refactoring and design patterns:** Nir Schechter ([nirsch06](https://github.com/nirsch06))
