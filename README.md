# Selenium Automation Framework

UI, API and database tests for [QA Practice](https://qapractice.hakdogan.com) with Java, Selenium WebDriver, REST Assured, JDBC, Cucumber and JUnit.

## You need

- Java 25
- Maven
- Google Chrome (Selenium finds the driver)
- Docker, for the API, database and Full Stack tests: start [qapractice-api](https://github.com/hakdogan1/qapractice-api) with `docker compose up -d --wait`

## Run the tests

| Command | What it does |
|---|---|
| `mvn clean test` | Runs all scenarios, one by one. You see the browser |
| `mvn clean test -Dheadless=true` | Runs them without a browser window |
| `mvn clean test -Dheadless=true -Dcucumber.execution.parallel.enabled=true` | Runs two browsers at the same time |
| `mvn clean test -Dcucumber.filter.tags="@smoke"` | Runs only the smoke scenarios |
| `mvn clean test -Dcucumber.filter.tags="@api or @db"` | Runs only the API and database scenarios. No browser opens |
| `mvn clean test -Dcucumber.filter.tags="@fullstack"` | Runs only the Full Stack scenarios: the page, the API and the database |
| `mvn clean test -Dcucumber.filter.tags="not @local"` | Runs only the UI scenarios. Docker is not needed |

The UI scenarios use the website. All other scenarios use only the API on your computer, never the one on the internet. In the Full Stack scenarios, Selenium sends the requests of the website to it.

## Run the tests on GitHub

`.github/workflows/ci.yml` runs on every pull request and every push to `main`:

1. Starts the practice API and its database in Docker with new demo data
2. Compiles the code with Java 25
3. Runs all API and database scenarios, and the `@smoke` scenarios of the pages
4. Keeps the Cucumber report for 14 days: open the run and download `cucumber-report`

To run all scenarios, start it by hand: Actions → CI → Run workflow.

## Run the tests on Jenkins

`Jenkinsfile` runs the same tests on a Linux agent with Docker:

1. Starts the practice API and its database with new demo data
2. Compiles the code in the test image of `ci/Dockerfile` (Java, Maven and Chromium)
3. Runs the scenarios. `SUITE` is `smoke` for the most important ones or `regression` for all of them
4. Shows the Cucumber and Allure reports on the page of the build

## See the report

`mvn allure:serve` opens the Allure report of the last run. The first time it downloads Allure (about 280 MB) into `.allure`.
A failed UI scenario has a screenshot and the JavaScript errors of the page. An API scenario has the requests and answers, without the tokens. A database scenario has the SQL and the rows as a table.

Without Allure, open `target/cucumber-report.html`.

## Folders

| Folder | What is inside |
|---|---|
| `src/test/resources/features` | Scenarios in plain English. `uitesting` has the UI Testing pages, `demoshop` the Demo Shop, `apitesting` the API, `dbtesting` the database and `fullstack` all three |
| `src/test/resources/files` | Files for the upload tests |
| `src/test/java/steps` | The code behind each sentence |
| `src/test/java/pages` | One page object for each page |
| `src/test/java/api` | All requests to the API |
| `src/test/java/db` | The connection to the database |
| `src/test/resources/schemas` | The form of an API answer (JSON Schema) |
| `src/test/java/hooks` | Screenshot, browser errors and closing the browser |
| `src/test/java/utils` | Browser, settings and the way from the website to the local API |
| `src/test/java/runners` | Starts Cucumber |
| `ci` | The test image for Jenkins |

## Settings and logins

**On your computer: `configuration.properties.example` ==> `configuration.properties`**

1. Copy the file: `cp src/test/resources/configuration.properties.example src/test/resources/configuration.properties`
2. Change your values only in `configuration.properties`.

| File in `src/test/resources` | What is inside | In Git |
|---|---|---|
| `configuration.properties` | Your own settings and logins | No, it is in `.gitignore` |
| `configuration.properties.example` | All settings, with the public demo logins of QA Practice | Yes |

Logins do not belong in Git, so `configuration.properties` stays on your computer. Never write a real password in the example file.
Without your own file, the tests use the demo values of the example file.

Change a value for a single run with `-D`, for example `-Dbase.url=http://localhost:3000`.

## License

[MIT](LICENSE)
