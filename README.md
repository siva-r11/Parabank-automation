# TekBank UI Automation — Java + Selenium + Cucumber

BDD test-automation framework for the TekBank (ParaBank) Registration,
Open New Account, and Fund Transfer modules.

## Stack
- Java 17, Maven
- Selenium WebDriver 4 + WebDriverManager
- Cucumber 7 (BDD) on JUnit 5 platform
- Jackson (writes `defect_report.json`)

## Project layout
```
pom.xml
Application Analysis & Requirements.txt   <- Step 1-3 deliverable
defect_report.json                        <- consolidated defects (Task 3)
test-cases/test_cases.csv                 <- 78 test cases (Task 1)
src/test/java/com/tekbank/
  pages/       Page Objects (Base, Login, Registration, OpenAccount, FundTransfer)
  stepdefs/    Cucumber step definitions (assertions + defect recording)
  hooks/       Driver lifecycle + defect flush
  runners/     TestRunner (JUnit 5 suite)
  utils/       DriverFactory, WaitUtils, Config, Defect, DefectRecorder
src/test/resources/features/  *.feature (Gherkin scenarios)
```

## Before you run (mandatory Step 1)
1. Open each form on the live app and **verify every element ID** against
   the DOM. Correct them in `pages/*.java` if they differ.
2. Create a valid TekBank account (or use provided credentials).
3. Record real empty/invalid submission behavior in
   `Application Analysis & Requirements.txt`.

## Run
```bash
# Visible browser, supply real login for module 2 & 3
mvn clean test -Dtest.user=YOUR_USER -Dtest.pass=YOUR_PASS

# Headless (CI)
mvn clean test -Dheadless=true -Dtest.user=YOUR_USER -Dtest.pass=YOUR_PASS

# Run one module by tag
mvn test -Dcucumber.filter.tags="@registration"
```

## Outputs
- `target/cucumber-report.html` — execution evidence (screenshot this for Task 3)
- `defect_report.json` — auto-written at suite end with every recorded defect

## How defect capture works
Negative step definitions do not hard-fail. When the app fails to reject
invalid input, they call `DefectRecorder` to append a defect and continue,
so a single run captures all defects. `Hooks.@AfterAll` serializes them to
`defect_report.json`. The happy-path scenarios hard-assert, because a broken
success path signals an environment problem.
