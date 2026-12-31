# Swag Labs Test Framework

A Java and Selenium framework for testing Swag Labs login, product browsing, cart, and checkout flows. TestNG provides data-driven, smoke, and parallel suites; Jenkins runs the suites from GitHub and publishes Allure reports.

## Requirements

- Java 17 or newer
- Maven
- Chrome or Edge

The project uses Selenium 4.54.0, TestNG 7.12.0, Allure TestNG 2.29.1, and Maven Surefire 3.5.6. Run the commands below from the project root.

## Running the suites

Run all tests:

```bash
mvn clean test "-DsuiteXmlFile=testng.xml"
```

Run the smoke group:

```bash
mvn clean test "-DsuiteXmlFile=testng-smoke.xml"
```

Run all tests in parallel (three threads):

```bash
mvn clean test "-DsuiteXmlFile=testng-parallel.xml" "-Dheadless=true"
```

To use Edge, add `"-Dbrowser=edge"`. To show the browser window, add `"-Dheadless=false"`. Chrome is the default browser, and headless mode is off by default. To open a local Allure report after a test run, use:

```bash
mvn allure:serve
```

## Project design

Page classes keep their locators private and provide the browser actions used by tests. Tests call page methods rather than locating elements directly. Expected values are stored in `TestData`. `BaseTest` keeps each browser session in a `ThreadLocal<WebDriver>` so parallel tests do not share drivers. The framework uses explicit waits and does not use `Thread.sleep`.

## Known application defect

The `problem_user` account displays the same broken image for multiple products. The `productImages` test checks that product image sources are unique, so this real application defect is expected to fail that test.

### Bug report: Repeated broken product images for problem_user

- **Steps to reproduce:** Log in as `problem_user` with the Swag Labs password, open the Products page, and inspect the six product images.
- **Expected result:** Each product displays its own correct image and has a unique image source.
- **Actual result:** Multiple products display the same broken image; the source is `sl-404-Cq1a9k9X.jpg`.

## Jenkins pipeline

The declarative `Jenkinsfile` defines `SUITE`, `BROWSER`, and `HEADLESS` parameters. Its stages check out the repository, compile the project, run the selected TestNG suite, and publish Allure results in `post { always { ... } }`, including when a test fails.

The Jenkins job is configured as **Pipeline script from SCM** and reads the `Jenkinsfile` from the GitHub repository's `main` branch. The Jenkins agent needs Java, Maven, a supported browser, and the Allure Jenkins plugin/tool configured.

The three suites were run in Jenkins:

- Build #6, `testng-smoke.xml`: 3 passed, 0 failed; **SUCCESS**.
- Build #7, `testng.xml`: 17 run, 16 passed, 1 expected `problem_user` image failure; **UNSTABLE**.
- Build #8, `testng-parallel.xml`: 17 run, 16 passed, 1 expected `problem_user` image failure; **UNSTABLE**.

The two requested Jenkins screenshots are stored in `docs/`:

![Jenkins job and build history](docs/jenkins-builds.png)

![Allure report for the full TestNG suite](docs/jenkins-allure-report.png)

## GitHub and SourceTree workflow

The project was developed in branches and merged to `main` through GitHub pull requests using SourceTree. The work includes the foundation, pages, tests, pipeline, documentation, Jenkins evidence, and smoke setup fix. The repository history contains descriptive commits, and the required README merge conflict was resolved in SourceTree.

The intentional merge conflict affected the project overview paragraph on line 3 of `README.md`. It was resolved by removing the conflict markers and combining the two descriptions into: “Swag Labs is tested with Java and Selenium across login, product browsing, cart, and checkout flows.”

## Answers

### 1. Problem user image bug report

- **Title:** Repeated broken product images for `problem_user`.
- **Steps:** Log in as `problem_user`, open the Products page, and inspect the six product images.
- **Expected result:** Each product shows its own correct image.
- **Actual result:** Multiple products use the same broken image source, `sl-404-Cq1a9k9X.jpg`.

### 2. What would be lost by using Assert instead of SoftAssert in catalogMatches?

With `SoftAssert`, the test continues checking the other products and reports collected mismatches at `assertAll()`; a regular `Assert` stops at the first mismatch. I temporarily changed the expected Backpack price from 29.99 to 28.99: both runs exposed that mismatch, but only the soft-assert run continued through the remaining product checks; I restored the expected price to 29.99 afterward.

### 3. Why must the driver use ThreadLocal for the parallel suite?

Each parallel test needs its own browser session, so `ThreadLocal` gives each test thread its own driver. Without it, tests could control the same browser, interfere with each other's pages, and produce unreliable results; the observed parallel run kept the expected 17-test count and the single expected image failure.

### 4. The login button ID changes tomorrow. How many files do you change, and why only that many?

Only `LoginPage` needs a change because that page class owns the login button locator. Tests call the page's login action and do not depend on the button's HTML ID.

### 5. Why is the Jenkins build yellow and not red? When would it be red?

The build is yellow (`UNSTABLE`) because the test run completed and found the expected `problem_user` image defect. It would be red if the build or setup failed, or if Jenkins could not complete the pipeline correctly.

### 6. Why does Jenkins read the Jenkinsfile from GitHub instead of from your PC?

Keeping the Jenkinsfile in GitHub makes pipeline changes shared, versioned, and reviewable with the project. It avoids making the team's build depend on a Jenkinsfile stored only on one person's computer.

## Submission checklist

- [x] Project source, Maven configuration, TestNG suites, Jenkinsfile, and README are in the repository.
- [x] Jenkins is configured to read the Jenkinsfile from GitHub using Pipeline script from SCM.
- [x] All three suites were run in Jenkins; results match the expected 3 passing smoke tests and 17 / 16 / 1 full and parallel results.
- [x] Jenkins and Allure screenshots are in `docs/`.
- [x] The README documents the application defect, answers, and merge-conflict resolution.
- [x] Project changes were committed through SourceTree branches and GitHub pull requests.
- [x] GitHub repository: [swag-labs-framework](https://github.com/Omar-Ramahi/swag-labs-framework)
