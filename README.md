# Swag Labs Test Framework

An automated test framework for the Swag Labs login, product catalog, cart, and checkout flows. It uses Java, Selenium WebDriver, TestNG, Maven, and Allure.

## Requirements

- Java 17 or newer
- Maven
- Chrome or Edge

Run the commands from the project root directory.

## Running the suites

```bash
mvn clean test
mvn clean test "-DsuiteXmlFile=testng-smoke.xml"
mvn clean test "-DsuiteXmlFile=testng-parallel.xml" "-Dheadless=true"
mvn clean test "-Dbrowser=edge" "-Dheadless=false"
mvn allure:serve
```

Chrome is the default browser. Set `-Dheadless=true` to run without a visible browser window, or set `-Dbrowser=edge` to use Edge. Viewing an Allure report requires the Allure command line tool or a compatible Maven setup.

## Project design

Each page class owns its page locators and browser actions. Tests call page methods instead of locating browser elements directly. Expected values are kept in `TestData`, and `BaseTest` stores each browser session in a `ThreadLocal` so parallel tests use separate drivers. The framework uses explicit waits and does not use `Thread.sleep`.

## Known image defect

The `productImages` test checks that the six product image sources are unique. The `problem_user` row is expected to fail because the site returns the same broken image source (`sl-404...jpg`) for multiple products.

**Bug report — Repeated broken product images for problem_user**

- **Steps:** Log in as `problem_user` and open the Products page.
- **Expected result:** Each product displays its own correct image.
- **Actual result:** Multiple products display the same broken image, with a source beginning `sl-404`.

## Jenkins setup

The `Jenkinsfile` defines suite, browser, and headless parameters. It builds and runs the selected Maven suite, then publishes Allure results in `post { always { ... } }` so the report step runs after a test failure as well.

Create a Jenkins Pipeline job using **Pipeline script from SCM**, then select the GitHub repository and `main` branch. Jenkins needs Java, Maven, a browser, and the Allure Jenkins plugin configured on its agent. Run the job once with each suite parameter and save the requested build and Allure screenshots under `docs/`.

## GitHub and SourceTree workflow

Create a public GitHub repository named `swag-labs-framework` with a README, then clone it with SourceTree and place this project in the cloned folder. Use the branches `feature/foundation`, `feature/pages`, `feature/tests`, and `feature/pipeline`. Merge each branch through a pull request, make at least 12 descriptive commits, and resolve the required README merge conflict in SourceTree.

## Answers

### What would be lost by using Assert instead of SoftAssert in catalogMatches?

A regular `Assert` stops the test at the first incorrect product price, so later product mismatches are not reported in that run. `SoftAssert` collects the failures and reports them together when `assertAll()` is called. To document the comparison, temporarily change one expected price in `TestData`, run the test with each assertion style, then restore the correct price.

### Why must the driver use ThreadLocal for the parallel suite?

Parallel methods need independent browser sessions. Without `ThreadLocal`, tests can share a driver and interfere with each other's pages and actions, causing unreliable results or an incorrect test count.

### If the login button ID changes, how many files need to change, and why?

Only `LoginPage` should need a change because it owns the login button locator. Tests use the page action and do not depend on the page's HTML locator details.

### Why is the Jenkins build yellow instead of red? When would it be red?

The build is unstable (yellow) when a test fails because it found the expected `problem_user` image defect, while the build and test process completed. It would be red if a build or setup stage failed, or the run could not complete correctly.

### Why should Jenkins read the Jenkinsfile from GitHub instead of a personal computer?

Keeping the Jenkinsfile in GitHub makes the pipeline part of the shared, versioned project. The team can review and reproduce pipeline changes without depending on configuration stored only on one person's computer.

### Which README line had the merge conflict, and how was it resolved?

Complete this answer after performing the required conflict in SourceTree. Record the actual README line and explain how the conflicting versions were combined before completing the merge.

## Submission checklist

The source files, Maven configuration, TestNG suites, Jenkinsfile, and this README are included. Creating the GitHub repository and pull requests, running Jenkins, recording the actual merge conflict, and adding screenshots under `docs/` require the student's own GitHub and Jenkins setup.
