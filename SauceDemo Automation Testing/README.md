# SauceDemo UI Test Automation

Selenium + Page Object Model + Cucumber + TestNG + Maven, testing https://www.saucedemo.com.
Read `docs/Onboarding_Guide.pdf` first. The manual test cases are in `../Test-Documentation/`.

## Requirements
JDK 17 or newer, Maven 3.9+, Git, Google Chrome (latest).

## Run (from this folder)
```
mvn clean test                                          # regression (not @known-bug)
mvn clean test -Dcucumber.filter.tags="@smoke"          # smoke only
mvn clean test -Dcucumber.filter.tags="@known-bug"      # expected to fail
mvn clean test -Dheadless=true                          # no visible browser
```
Report: `target/cucumber-reports/report.html`

## Rules in one breath
- Locators only in `pages/`. Assertions only in `steps/`.
- One sentence = one step definition.
- Work on `feature/<name>-<module>` branches; never push to `main` directly.