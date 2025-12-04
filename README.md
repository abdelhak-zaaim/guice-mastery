# ⚡ Guice Mastery — The Complete Modular Guide to Dependency Injection

Welcome to **Guice Mastery**, a fully modular, hands-on learning project designed to take you from **beginner → advanced** in Google Guice.  
This repo is structured like a real enterprise codebase so you can learn DI the way big companies actually use it.

Everything you need is in one place: fundamentals, advanced patterns, AOP, testing, real-world systems — all organized in isolated modules for the cleanest learning path possible.

---

## 🌱 Why This Repo Exists

Guice is insanely powerful but not widely taught. This project exists to help you:

- Understand **how DI works under the hood**
- Write clean, maintainable, testable code  
- Master Guice modules, scopes, AOP, factories, and multibindings  
- Build real-world systems using DI  
- Prepare for enterprise-level Java work

Whether you're a student, backend dev, or preparing for interviews — this repo will level you up.

---

## 🧩 Project Structure (Multi-Module)
```
guice-mastery/
│
├── guice-basics/ # Foundation of DI and essential bindings
├── guice-scopes/ # Object lifecycles + custom scopes
├── guice-advanced/ # Factories, multibindings, TypeLiterals...
├── guice-aop/ # AOP interceptors: logging, timing, validation
├── guice-realworld/ # Mini real-world systems using DI
└── guice-testing/ # JUnit testing with overridden bindings
```
Each module contains:
- 🌟 Explanations  
- 🧪 Runnable examples  
- 📁 Clean package structure  

---

## 🚀 Getting Started

### 1️⃣ Clone the repo
```bash
git clone https://github.com/abdelhak-zaaim/guice-mastery.git
cd guice-mastery
```

### 2️⃣ Build everything
```bash
mvn clean install
```

### 3️⃣ Run a specific module's example
```bash
cd guice-basics
mvn exec:java
```

📘 Modules Overview

🔹 1. guice-basics  
The foundation of dependency injection.  
Covers:
- Constructor, field & method injection
- bind() and implementation selection
- @Named & custom annotations
- Providers
- toInstance, toConstructor, toProvider

Concepts learned here will follow you through every module.

🔹 2. guice-scopes  
Master object lifecycles.  
Includes:
- @Singleton
- No-scope (new instance every time)
- Custom scope implementation
- Thread-scope example (super useful in real apps)

This teaches how to control memory & instance behavior in DI-based apps.

🔹 3. guice-advanced  
Deep dive into powerful features.  
You’ll learn:
- AssistedInject (runtime parameters)
- Multibindings (SetBinder, MapBinder)
- OptionalBinder
- TypeLiteral for generic classes
- Environment modules (DevModule vs ProdModule)

After this, you’re basically a DI wizard.

🔹 4. guice-aop  
Clean cross-cutting concerns using Guice AOP.  
Implement:
- Logging interceptors
- Validation interceptors
- Execution time measurement
- Security-style interceptors

AOP is a major skill used in large systems (Spring, Jakarta, etc.) — mastering it here is a huge W.

🔹 5. guice-realworld  
Mini real-world projects built fully with DI.  
Examples:
- User Service + Repository
- Payment processor with multiple providers (Stripe, PayPal, etc.)
- Plugin architecture using multibindings
- CLI App powered by Guice
- Config management + environment switching

This module helps you see Guice in production-like situations.

🔹 6. guice-testing  
Enterprise testing with Guice.  
Learn:
- How to override modules for tests
- Using fakes instead of mocks
- JUnit integration
- Test scopes

Testing + DI = ultra-clean, maintainable code.

📦 Tech Used
- Java 17+
- Google Guice (latest stable)
- Maven (multi-module structure)
- JUnit 5

🧠 Learning Roadmap
1. Start with guice-basics  
2. Move to guice-scopes  
3. Explore guice-advanced  
4. Build interceptors in guice-aop  
5. Apply everything in guice-realworld  
6. Finish with guice-testing

By the end, you’ll understand DI at a level most Java devs never reach.

🤝 Contributing
Have ideas? Want to add modules?  
Pull requests are open — let’s make this the best Guice resource on GitHub.

❤️ Author
Created with good vibes by Abdelhak.  
If this repo helps you, consider giving it a ⭐ so more devs can level up.

---

If you want, I can also generate a **banner/logo** for the repo, or create **example code for each module** so your repo is ready to push instantly.

