# ⚡ Guice Mastery — The Complete Modular Guide to Dependency Injection

A multi-module, hands-on learning project that takes you from beginner → advanced in Google Guice with real-world patterns, AOP, testing, and more.

<!-- Badges: replace with your actual workflow/status badges -->
<p align="left">
  <a href="#"><img src="https://img.shields.io/badge/Java-21+-blue" alt="Java 21+" /></a>
  <a href="#"><img src="https://img.shields.io/badge/Maven-multi--module-orange" alt="Maven multi-module" /></a>
  <a href="#"><img src="https://img.shields.io/badge/Guice-latest-success" alt="Guice latest" /></a>
  <a href="#"><img src="https://img.shields.io/badge/JUnit-5-brightgreen" alt="JUnit 5" /></a>
  <a href="#"><img src="https://img.shields.io/badge/License-Apache--2.0-lightgrey" alt="License" /></a>
</p>

---

## Highlights
- Modular structure mirroring real enterprise codebases
- Covers fundamentals, scopes, advanced bindings, AOP, testing, and real-world systems
- Runnable examples in each module with clean package layout
- Designed for fast onboarding and deep DI understanding

---

## Table of Contents
- Why This Repo Exists
- Project Structure
- Prerequisites
- Quick Start
- Build
- Run Examples (per module)
- Modules Overview
- Learning Roadmap
- Troubleshooting
- FAQ
- Contributing
- License
- Acknowledgements

---

## 🌱 Why This Repo Exists
Guice is powerful but under-taught. This project helps you:
- Understand how DI works under the hood
- Write clean, maintainable, testable code
- Master modules, scopes, AOP, factories, and multibindings
- Build real-world systems using DI
- Prepare for enterprise-level Java work

---

## 🧩 Project Structure (Multi-Module)
```
guice-mastery/
│
├── guice-basics/      # Foundation of DI and essential bindings
├── guice-scopes/      # Object lifecycles + custom scopes
├── guice-advanced/    # Factories, multibindings, TypeLiterals...
├── guice-aop/         # AOP interceptors: logging, timing, validation
├── guice-realworld/   # Mini real-world systems using DI
└── guice-testing/     # JUnit testing with overridden bindings
```
Each module contains:
- 🌟 Explanations
- 🧪 Runnable examples
- 📁 Clean package structure

---

## ✅ Prerequisites
- Java 17+
- Maven 3.8+
- macOS or Linux recommended; shell examples use zsh/bash
- Optional: IntelliJ IDEA (recommended), VS Code, or your preferred IDE

---

## 🚀 Quick Start
1. Clone
```bash
git clone https://github.com/abdelhak-zaaim/guice-mastery.git
cd guice-mastery
```
2. Verify environment
```bash
java -version
mvn -v
```
3. Build all modules
```bash
mvn clean install
```

---

## 🏗️ Build
- Root build (all modules):
```bash
mvn -T 1C clean verify
```
- Build a single module (example):
```bash
cd guice-basics
mvn -q clean package
```
- Optional quick validation:
```bash
mvn -q validate
```

---

## ▶️ Run Examples (per module)
- Basics
```bash
cd guice-basics
mvn exec:java
```
- Scopes
```bash
cd guice-scopes
mvn exec:java
```
- Advanced
```bash
cd guice-advanced
mvn exec:java
```
- AOP
```bash
cd guice-aop
mvn exec:java
```
- Real-world
```bash
cd guice-realworld
mvn exec:java
```
- Testing (runs tests)
```bash
cd guice-testing
mvn -q test
```
- Root sample (if present):
```bash
mvn exec:java -pl . -am
```

---

## 📘 Modules Overview
🔹 1. guice-basics — The foundation of dependency injection.
Covers:
```
- Constructor, field & method injection
- bind() and implementation selection
- @Named & custom annotations
- Providers
- toInstance, toConstructor, toProvider
```

🔹 2. guice-scopes — Master object lifecycles.
Includes:
```
- @Singleton
- No-scope (new instance every time)
- Custom scope implementation
- Thread-scope example (super useful in real apps)
```

🔹 3. guice-advanced — Deep dive into powerful features.
You’ll learn:
```
- AssistedInject (runtime parameters)
- Multibindings (SetBinder, MapBinder)
- OptionalBinder
- TypeLiteral for generic classes
- Environment modules (DevModule vs ProdModule)
```

🔹 4. guice-aop — Clean cross-cutting concerns using Guice AOP.
Implement:
```
- Logging interceptors
- Validation interceptors
- Execution time measurement
- Security-style interceptors
```

🔹 5. guice-realworld — Mini real-world projects built fully with DI.
Examples:
```
- User Service + Repository
- Payment processor with multiple providers (Stripe, PayPal, etc.)
- Plugin architecture using multibindings
- CLI App powered by Guice
- Config management + environment switching
```

🔹 6. guice-testing — Enterprise testing with Guice.
Learn:
```
- How to override modules for tests
- Using fakes instead of mocks
- JUnit integration
- Test scopes
```

---

## 🧠 Learning Roadmap
```
1. Start with guice-basics
2. Move to guice-scopes
3. Explore guice-advanced
4. Build interceptors in guice-aop
5. Apply everything in guice-realworld
6. Finish with guice-testing
```
Outcome: You’ll understand DI at a level most Java devs never reach.

---

## 🛠️ Troubleshooting
- Maven build fails or is slow:
  - Ensure Java 17 is active (check `java -version`).
  - Clean local cache: `mvn -q dependency:purge-local-repository -DreResolve=false` then `mvn clean verify`.
  - Delete `~/.m2/repository` selectively if needed.
- IDE doesn’t recognize modules:
  - Reimport Maven project; in IntelliJ: Maven tool window → Reimport.
  - Ensure the root `pom.xml` declares each module.
- `exec:java` fails:
  - Verify `Main.java` exists at `src/main/java/com/guice/mastery/Main.java` in the module.
  - Check the `maven-exec-plugin` config in the module `pom.xml`.

---

## ❓ FAQ
- Which Java/Guice versions? Java 17+, latest stable Guice.
- Do modules depend on each other? Modules are isolated for learning; the root build assembles all.
- How do I run tests? `mvn -q test` at root or inside `guice-testing/`.
- Can I use another IDE? Yes. IntelliJ is recommended for Guice-heavy projects.

---

## 🤝 Contributing
Pull requests welcome!
- Open an issue or draft PR describing the change.
- Follow existing style and module naming conventions.
- Include tests for new examples (JUnit 5).
- Keep commits atomic and messages clear.

---

## 📄 License
Licensed under the Apache-2.0 License. See `LICENSE` for details.

---

## ❤️ Acknowledgements
Created with good vibes by Abdelhak Zaaim.
Thanks to the Google Guice and JUnit communities for excellent tooling and docs.
If this repo helps you, consider giving it a ⭐ so more devs can level up.
