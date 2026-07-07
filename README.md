# Bank Demo Automation Framework

Selenium test automation for the SecureBank demo app at <https://qaplayground.com/bank>.

Built with Java 17, Selenium, Cucumber (BDD), TestNG, Spring (for wiring), and Allure for reporting. Tests run in parallel, each in its own browser session.

## Requirements

- Java 17 or newer
- Maven
- Google Chrome

## Setup

1. Copy `.env.example` to a new file named `.env` in the project root.
2. Fill in the real values in `.env` (base URL, admin and viewer credentials, browser, headless mode).

## Running the tests

Run everything:

```bash
mvn test
```

Run one feature area by tag:

```bash
mvn test -Dcucumber.filter.tags="@login"
mvn test -Dcucumber.filter.tags="@dashboard"
mvn test -Dcucumber.filter.tags="@accounts"
mvn test -Dcucumber.filter.tags="@transactions"
```

Run a single scenario by name:

```bash
mvn test -Dcucumber.filter.name="Successful login as admin"
```

Tests run in parallel across 4 threads by default (see `testng.xml`). Each scenario gets its own browser session — nothing is shared between them except the login session, which is captured once per user role and reused across scenarios to save time.

## Viewing the report

After a test run:

```bash
mvn allure:serve
```

This builds the report and opens it in your browser.

Or generate a static copy instead:

```bash
mvn allure:report
```

Open `target/site/allure-maven-plugin/index.html`.

Every scenario gets a screenshot attached, pass or fail. Failed scenarios also get a screen recording attached.

## Project layout

- `src/main/java` — the reusable framework: page objects, config, driver setup, request models.
- `src/test/java` — the actual tests: Cucumber step definitions, hooks, the test runner.
- `src/test/resources/features` — the Gherkin feature files.

## Users

The app has two roles, both set via `.env`:

- **admin** — full access (can create accounts and transactions).
- **viewer** — read-only (can view accounts and transactions but not create or edit them).
