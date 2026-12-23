# GreenCart UI automation

This project uses Playwright Java with TestNG and the Page Object Model.

## Structure

- `src/main/java/org/zfd/spm/pages` contains page objects and UI actions.
- `src/test/java/org/zfd/spm` contains the Playwright test lifecycle and test cases.

## Run

Install the Playwright Chromium browser, then run the tests with Maven:

```bash
mvn exec:java -e -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install chromium"
mvn test
```

The test uses `https://rahulshettyacademy.com/seleniumPractise/#/` by default. Override it with `-Dgreencart.baseUrl=<url>`. Set `-Dheadless=false` to show the browser.
