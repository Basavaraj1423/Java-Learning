# Java learning roadmap

## 1. Core Java

Master these concepts first.

- Classes, objects, constructors
- OOP: inheritance, polymorphism, abstraction, encapsulation
- `this`, `super`, `static`, `final`
- Strings, String Pool, immutability
- Arrays and methods
- Exception handling
- Interfaces vs abstract classes
- Access modifiers and packages
- Wrapper classes, autoboxing and unboxing

## 2. Collections Framework

High priority for interviews

- `ArrayList` vs `LinkedList`
- `HashMap`, `HashSet`, `TreeMap`
- `List`, `Set`, `Map`, `Queue`
- How `HashMap` works internally
- `equals()` and `hashCode()`
- `Comparable` vs `Comparator`
- Iterator and `ConcurrentModificationException`

## 3. Java 8+ features

Essential for modern Java development

- Lambda expressions
- Functional interfaces
- Stream API: `map`, `filter`, `sorted`, `reduce`
- `Optional`
- Method references
- Default and static interface methods
- Modern Java features from Java 11, 17 and 21 at a practical level

## 4. Advanced Core Java

- JVM, JRE and JDK
- Stack vs heap memory
- Garbage collection
- Multithreading and concurrency
- `synchronized`, `volatile`, locks
- ExecutorService and CompletableFuture
- Generics
- Java I/O and basic file handling

## 5. SQL + JDBC + Hibernate/JPA

- SQL joins, subqueries, grouping and indexes
- Transactions and ACID properties
- JDBC connection and CRUD operations
- Hibernate entity mapping
- JPA repositories
- Lazy vs eager loading
- N+1 query problem
- Entity relationships and transaction management

## 6. Spring Boot

Job-ready skill

- Dependency Injection and IoC
- Spring Beans and bean lifecycle
- Spring Boot configuration and profiles
- REST APIs and HTTP methods
- DTOs and validation
- Global exception handling
- Spring Data JPA
- Spring Security and JWT
- JUnit 5 and Mockito testing

## 7. Backend engineering + interview preparation

- Microservices fundamentals
- Git, Maven, Jenkins and Docker basics
- Linux commands and application logs
- Debugging, root-cause analysis and production issues
- DSA: arrays, strings, hash maps, linked lists, stacks, queues and trees
- Basic system design and API design

## What should you practise in your Java repository?

Since you're already organising your Java learning into packages, continue that approach:

```
java-learning/
└── src/
    └── com/b2r/java/
        ├── basics/
        ├── strings/
        ├── oops/
        ├── arrays/
        ├── collections/
        ├── java8/
        ├── exceptions/
        ├── multithreading/
        └── practice/
```

For every topic, follow this cycle:

1. Understand the concept.
2. Write a small program yourself.
3. Explain how it works without looking at notes.
4. Solve 3–5 interview questions related to it.
5. Save concise notes in your repository.