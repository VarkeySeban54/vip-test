# VIP Vape - Selenium + Cucumber BDD Framework

This repository contains a Java test automation framework built from scratch for **https://vipvape.ca/** using:

- Selenium WebDriver
- Cucumber (BDD)
- JUnit 4
- Maven
- WebDriverManager

## Project structure

```text
src
 └─ test
    ├─ java
    │  └─ com.vipvape
    │     ├─ hooks        # Cucumber setup/teardown hooks
    │     ├─ pages        # Page objects
    │     ├─ runners      # Cucumber JUnit runner
    │     ├─ steps        # Step definitions
    │     └─ utils        # Driver + config utilities
    └─ resources
       ├─ config          # config.properties
       └─ features        # .feature files
```

## Prerequisites

- Java 17+
- Maven 3.8+
- Chrome/Firefox/Edge installed (based on selected `browser`)

## Run tests

Default run:

```bash
mvn test
```

Run with CLI overrides:

```bash
mvn test -Dbrowser=firefox -Dheadless=true -Dbase.url=https://vipvape.ca/
```

## Configuration

File: `src/test/resources/config/config.properties`

- `base.url`
- `browser` (`chrome`, `firefox`, `edge`)
- `headless` (`true`/`false`)
- `implicit.wait.seconds`
- `page.load.timeout.seconds`

## Reports

After execution:

- HTML report: `target/cucumber-report/cucumber.html`
- JSON report: `target/cucumber-report/cucumber.json`
