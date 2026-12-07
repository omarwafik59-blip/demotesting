# demotesting - Selenium + Java practice suite

A small UI automation project I built while learning test automation, kept here as working proof of the basics: Java, Selenium WebDriver, TestNG, Maven, screenshots on failure and an HTML report.

## Stack

| Tool | Version |
| --- | --- |
| Java | 17 |
| Selenium WebDriver | 4.21 |
| TestNG | 7.7 |
| WebDriverManager | 5.8 |
| ExtentReports | 5.1 |
| Maven | surefire 3.2 |

## What is in here

| File | What it does |
| --- | --- |
| `TheardTest` | Opens Google, types a search with the Actions API and checks the result page title. |
| `SixthTest` | Checks the Google page title and uses the test listener, so a failure writes a screenshot and an ExtentReports entry. |
| `FourthTest` | Facebook login, create-account form and the "forgotten password" link. Kept as an example, not part of the automated run. |
| `FifthTest` | Facebook login driven by a TestNG `DataProvider` with three sets of invalid credentials. Kept as an example, not part of the automated run. |
| `firsttest`, `secondtest` | Small tests grouped as `smoke` and `regression`, used to show TestNG groups. |
| `ScreenshotUtil` | Saves a PNG of the page when a test fails. |
| `TestListener` | TestNG listener that builds the ExtentReports HTML report. |

## How to run

```
mvn test
```

The report is written to `test-output/ExtentReport.html` and screenshots go to `test-output/screenshots/`.

To run the Facebook examples by hand, remove them from the surefire excludes in `pom.xml` first.

## CI

`.github/workflows/test.yml` runs `mvn test` on every push to `main`.

## Notes

- All credentials and emails in this repo are fake test data.
- These tests run against public websites, so they depend on those sites being reachable from the machine that runs them.
