# Enterprise SDET Automation Platform & CI/CD Quality Pipeline

> **A Java + Selenium + TestNG automation framework being developed into a CI/CD-driven quality engineering platform.**
>
> **Project status:** Active development · Framework foundation established · UI test coverage expanding

[![Java](https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Selenium](https://img.shields.io/badge/Selenium-4.x-43B02A?logo=selenium&logoColor=white)](https://www.selenium.dev/)
[![TestNG](https://img.shields.io/badge/TestNG-7.x-FF7F00)](https://testng.org/)
[![Maven](https://img.shields.io/badge/Maven-Build-C71A36?logo=apachemaven&logoColor=white)](https://maven.apache.org/)
[![Status](https://img.shields.io/badge/Status-In%20Development-2271b1)](#implementation-status)

**Application under test:** [Automation Exercise](https://automationexercise.com/)  
**Test scenarios:** [Official Automation Exercise test cases](https://automationexercise.com/test_cases)  
**Repository:** [Enterprise-SDET-Automation-Platform-CI-CD-Quality-Pipeline](https://github.com/GauravBhardwaj4/Enterprise-SDET-Automation-Platform-CI-CD-Quality-Pipeline)

---

## Overview

This repository documents the iterative development of a **maintainable end-to-end test automation framework** using **Java, Selenium WebDriver, TestNG, and Maven**. It is designed to evolve into a broader **software quality engineering platform** with parallel browser execution, API-assisted testing, containerized test infrastructure, automated reporting, security scans, and pull-request quality gates.

Unlike a collection of independent Selenium scripts, the project emphasizes **separation of concerns, reusable components, test isolation, readable assertions, and reproducible execution**. Features are introduced incrementally and validated before being added to the pipeline.

### Engineering goals

- Automate realistic e-commerce workflows against **Automation Exercise**.
- Apply the **Page Object Model (POM)** to keep locators and page actions separate from test assertions.
- Centralize browser creation and cleanup using **TestNG lifecycle hooks**.
- Support **thread-isolated WebDriver instances** with `ThreadLocal<WebDriver>`.
- Build dependable tests using **explicit waits**, strong assertions, and failure diagnostics.
- Integrate quality controls into **GitHub Actions** as features become ready.
- Measure execution time, reliability, and coverage rather than claiming unverified performance improvements.

---

## Implementation status

The table below distinguishes demonstrated work from future objectives. Planned items are **not represented as operational features**.

| Capability | Status | Notes |
| --- | --- | --- |
| Maven / Java project setup | ✅ Implemented | Main sources compiled successfully |
| Selenium + TestNG execution | ✅ Implemented | Local test run confirmed passing |
| `BaseTest` lifecycle hooks | ✅ Implemented | Chrome setup and browser teardown |
| `DriverFactory` using `ThreadLocal<WebDriver>` | ✅ Implemented | Thread-isolated storage and cleanup |
| Initial `LoginPage` page object | ✅ Started | Basic navigation action |
| Collections-based Selenium practice | ✅ Practiced | `findElements`, `List<WebElement>`, visibility checks |
| Official application test-case coverage | 🚧 In progress | Building scenarios incrementally |
| Page Object Model coverage and reusable waits | 📋 Planned | Expand page and component classes |
| Data-driven and cross-browser execution | 📋 Planned | TestNG DataProviders, Chrome/Firefox |
| Failure screenshots, listeners, reports | 📋 Planned | Allure and/or another reporting option |
| Parallel regression suite | 📋 Planned | Validate thread-safe test isolation |
| API-assisted test setup | 📋 Planned | Only for supported API operations |
| Docker / Selenium Grid | 📋 Planned | Containerize test runner and browser infrastructure |
| GitHub Actions workflow | 📋 Planned | Build, test, scan, report, quality gates |
| SonarQube / OWASP Dependency-Check | 📋 Planned | Static analysis and dependency vulnerability checks |

> **Note:** A passing local test verifies the framework's basic execution path; it does not establish full regression coverage, parallel stability, or CI readiness.

---

## Target application and test coverage

The framework uses [Automation Exercise](https://automationexercise.com/), a public e-commerce practice application. The [official test case catalog](https://automationexercise.com/test_cases) serves as the functional requirements baseline.

| Test area | Planned coverage |
| --- | --- |
| Authentication | User registration, successful/unsuccessful login, logout, duplicate registration |
| Site navigation | Home, test cases, contact form |
| Product discovery | Product listing, detail pages, search, categories, brands, reviews |
| Shopping cart | Add, remove, quantity, cart persistence |
| Checkout | Checkout steps, order-related validations, address and invoice checks |
| Subscription | Subscription from relevant application pages |
| UI behavior | Scrolling, navigation controls, visibility and state checks |

Each automated scenario should trace back to an official case ID and include a clear **precondition, action, assertion, and cleanup strategy**.

### Example test traceability

| Official case | Scenario | Automation status |
| --- | --- | --- |
| TC03 | Login with incorrect email and password | Planned |
| TC07 | Verify Test Cases page | In development |
| TC09 | Search product | Planned |
| TC12 | Add products to cart | Planned |
| TC25 | Scroll up using arrow button | Planned |

---

## Architecture

```text
                          Developer / QA
                               │
                         Commit or PR
                               │
                               ▼
                    GitHub Actions (planned)
                               │
                 ┌─────────────┴─────────────┐
                 ▼                           ▼
          Build & static checks       Dependency scanning
                 │                           │
                 └─────────────┬─────────────┘
                               ▼
                     Automated UI tests
                     Maven + TestNG
                               │
                ┌──────────────┴──────────────┐
                ▼                             ▼
        Page Object Model               DriverFactory
         Page interactions             ThreadLocal driver
                │                             │
                └──────────────┬──────────────┘
                               ▼
                   Selenium WebDriver
                               │
               Browser execution / Grid
                               │
                               ▼
                      Automation Exercise
                               │
                               ▼
               Assertions, reports, artifacts
                               │
                               ▼
                 PR quality gate (planned)
```

**Current execution path:** TestNG → `BaseTest` → `DriverFactory` → ChromeDriver → Automation Exercise. The remaining pipeline stages are design targets.

### Design principles

**Page Object Model.** Page classes own selectors and user interactions, while test classes own validations. This reduces duplicated locators and makes UI changes easier to maintain.

**Thread-isolated browser lifecycle.** `DriverFactory` stores drivers per thread with `ThreadLocal`; `BaseTest` handles setup and teardown. Parallel safety will be verified when parallel execution is added.

**Reliable synchronization.** Prefer Selenium explicit waits around meaningful UI states instead of fixed `Thread.sleep()` delays.

**Test independence.** Scenarios should avoid relying on the outcome or ordering of unrelated tests and should clean up created state where practical.

**Evidence-led quality gates.** A CI pipeline should fail on relevant test or scan failures, preserve useful evidence, and report measured outcomes.

---

## Technology stack

| Layer | Technology | Purpose |
| --- | --- | --- |
| Language | Java (compiler release 21) | Test implementation |
| Browser automation | Selenium WebDriver 4 | Browser interaction |
| Test framework | TestNG 7 | Test lifecycle and assertions |
| Build and execution | Maven, Maven Surefire | Dependency management and test runs |
| Logging | SLF4J | Application/test logging |
| Page modeling | Page Object Model | Maintainable UI abstractions |
| Reporting *(planned)* | Allure | Execution results and attachments |
| API testing *(planned)* | REST Assured | API checks and supported test setup |
| Containerization *(planned)* | Docker, Selenium Grid | Portable browser test execution |
| CI/CD *(planned)* | GitHub Actions | Automated verification on changes |
| Quality/security *(planned)* | SonarQube, OWASP Dependency-Check | Static analysis and dependency review |

---

## Repository structure

The tree below shows the **current primary packages**, followed by planned additions. Actual files may evolve as the framework grows.

```text
Enterprise-SDET-Automation-Platform-CI-CD-Quality-Pipeline/
├── src/
│   ├── main/
│   │   └── java/com/sdet/
│   │       ├── pageobjects/
│   │       │   └── LoginPage.java
│   │       └── utils/
│   │           └── DriverFactory.java
│   └── test/
│       ├── java/
│       │   ├── com/sdet/tests/
│       │   │   ├── base/
│       │   │   │   └── BaseTest.java
│       │   │   └── TestCases/
│       │   │       └── ...
│       │   └── Practice/
│       │       └── TestClass.java
│       └── resources/
│           └── logging.properties
├── pom.xml
└── README.md

# Planned additions (not yet guaranteed to exist):
# .github/workflows/sdet-pipeline.yml
# docker-compose.yml
# Dockerfile.test
# testng-parallel.xml
# config files, listeners, reports, test-data fixtures
```

---

## Getting started

### Prerequisites

- **JDK 21 or later**, with Maven configured to compile for Java 21
- **Maven**
- **Google Chrome** available locally
- **IntelliJ IDEA** (optional, recommended for local TestNG execution)
- Internet access to Automation Exercise

### Clone the repository

```bash
git clone https://github.com/GauravBhardwaj4/Enterprise-SDET-Automation-Platform-CI-CD-Quality-Pipeline.git
cd Enterprise-SDET-Automation-Platform-CI-CD-Quality-Pipeline
```

### Compile the framework and tests

```bash
mvn clean test-compile
```

### Run a specific TestNG test

In IntelliJ, open a test method, right-click it, and select **Run**. This is the most predictable way to execute the current practice tests while suite organization is still in progress.

Once the TestNG suite XML has been verified and checked in, Maven execution can use:

```bash
mvn clean test
```

> **Important:** The current Maven configuration may reference `testng.xml`; make sure the suite file exists and lists intended tests before running the full suite. Do not assume every class in the repository belongs to the regression suite.

---

## Roadmap

### Phase 1 — Framework foundations

- [x] Maven / Selenium / TestNG project setup
- [x] Centralized browser setup and teardown
- [x] `ThreadLocal<WebDriver>` factory
- [x] Initial POM class and local Selenium exercises
- [ ] Stable smoke suite with explicit waits and meaningful assertions

### Phase 2 — Functional automation

- [ ] Automate official test cases by module
- [ ] Centralize common page components and waits
- [ ] Add TestNG groups and DataProviders
- [ ] Configure cross-browser execution
- [ ] Validate test independence and parallel behavior

### Phase 3 — Diagnostics and reporting

- [ ] Screenshot on failure
- [ ] TestNG listeners and structured logging
- [ ] Allure results and report generation
- [ ] Capture test artifacts in CI

### Phase 4 — Containerized execution and APIs

- [ ] Dockerize the test runner
- [ ] Add Selenium Grid as needed
- [ ] Integrate supported API test flows
- [ ] Verify execution parity between local and CI environments

### Phase 5 — CI/CD quality pipeline

- [ ] GitHub Actions build and test stages
- [ ] SonarQube static analysis
- [ ] OWASP dependency scanning
- [ ] Pull-request test results and failure artifacts
- [ ] Enforce appropriate merge checks
- [ ] Benchmark sequential vs. parallel regression runtime

> Automation Exercise is a **publicly hosted application**, not an application bundled with this repository. Docker will initially run the **test infrastructure**, not a local copy of the website.

---

## Metrics and evidence

As the framework matures, this section will be updated using **actual measured results** rather than estimates.

| Metric | Current baseline | Target |
| --- | --- | --- |
| Verified local TestNG execution | Passing sample test | Stable smoke/regression suite |
| Official case automation coverage | In progress | Tracked by official test ID |
| Parallel execution | Not yet benchmarked | Independent concurrent runs |
| Execution time reduction | Not yet measured | Report sequential/parallel comparison |
| CI quality gate | Not yet deployed | Verified PR enforcement |

When available, CI workflow badges, example Allure reports, and execution screenshots will be added here.

---

## Learning and interview value

This project is designed to demonstrate the ability to explain not just **what** a framework does, but **why** it is structured this way:

- Why `ThreadLocal` is used to isolate WebDriver instances
- How TestNG setup and teardown hooks interact with Page Objects
- When `findElement` differs from `findElements`
- Why explicit waits are safer than fixed delays
- How to design reliable, independent regression tests
- What makes a CI quality gate meaningful
- How to investigate failures using logs, screenshots, and test results

---

## Author

**Gaurav Bhardwaj**  
**Focus:** Software QA · Java Selenium Automation · SDET · CI/CD Quality Engineering  
**GitHub:** [GauravBhardwaj4](https://github.com/GauravBhardwaj4)

---

**Disclaimer:** This is an independent learning and portfolio project. [Automation Exercise](https://automationexercise.com/) is an external demonstration website. Test execution must respect the website's availability and usage conditions.
