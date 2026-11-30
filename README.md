# Swag Labs UI Test Automation

A Selenium WebDriver test project for the public [SauceDemo](https://www.saucedemo.com/) practice site. It uses Java, TestNG, Maven, and the Page Object Model.

The suite currently contains **20 test runs** across five test classes. Data-driven tests create separate runs for each row in their CSV files.

## Technology

| Tool | Use |
|------|-----|
| Java 11 | Test implementation |
| Selenium WebDriver 4 | Browser automation |
| TestNG | Test execution and data providers |
| Maven | Multi-module build and dependencies |
| ExtentReports | HTML test report and failure screenshots |

## Project structure

```text
selenium-swaglabs-tests
├── pom.xml
├── framework-core
│   └── src/main/java/com/teju/framework
│       ├── config       Configuration reader
│       ├── driver       Browser creation and thread-local driver management
│       ├── pages        Shared page actions and waits
│       ├── utils        CSV and screenshot utilities
│       ├── listeners    TestNG reporting listener
│       └── reporting    ExtentReports setup
└── ui-tests
    ├── src/main/java/com/teju/saucedemo/pages   SauceDemo page objects
    ├── src/main/resources/config.properties     Site URL and browser settings
    └── src/test
        ├── java/com/teju/saucedemo/tests        Test classes
        └── resources
            ├── testng.xml
            └── testdata                            CSV test data
```

## Current test coverage

| Test class | Coverage | Runs |
|------------|----------|-----:|
| `LoginTests` | Valid login, locked user, and four invalid credential examples | 6 |
| `InventoryTests` | Six products, default A-to-Z order, three other sort orders, and return from product details | 6 |
| `CartTests` | Add one item, add multiple items, and remove an item from inventory | 3 |
| `CheckoutTests` | Complete a purchase and validate three missing checkout fields | 4 |
| `SessionTests` | Log out and return to the login page | 1 |
| **Total** |  | **20** |

The invalid login cases are in `ui-tests/src/test/resources/testdata/invalid-logins.csv`. Checkout validation cases are in `ui-tests/src/test/resources/testdata/checkout-validation.csv`.

## Run the tests

Requirements: Java 11 or newer, Maven 3.9 or newer, and Google Chrome.

From the folder containing the top-level `pom.xml`, run:

```bash
mvn clean test
```

Chrome runs headlessly by default. To watch the browser while the tests run:

```bash
mvn clean test -Dheadless=false
```

You can also use the second command in an Eclipse Maven Build run configuration. Save the configuration to reuse it.

## Output

- HTML report: `ui-tests/target/extent-report.html`
- Failure screenshots: `ui-tests/target/screenshots/`
- TestNG and Surefire results: `ui-tests/target/surefire-reports/`

Each test starts a fresh browser session, so tests run independently. The TestNG suite runs the test classes in parallel.
