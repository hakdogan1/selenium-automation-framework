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

## Settings

The settings are in `src/test/resources/configuration.properties`. Change one for a single run with `-D`, for example `-Dbase.url=http://localhost:3000`.
The demo users, tokens and database passwords are public and only for practice. Never write a real password in this file.
