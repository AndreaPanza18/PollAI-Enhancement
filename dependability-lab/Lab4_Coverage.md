# Lab 4: Coverage

We measured the code coverage with JaCoCo, and used it as a quality gate for the CI/CD pipeline.

## Classes to test
The coverage was computed on all the production classes of the `webapp` module.

This module contains services, controllers and entities that manage the business logic of the app.

The DAO interfaces and Config have no executable code, so we configured JaCoCo to exclude them from the analysis.

The 10 Selenium tests need the application running on `localhost:8080`, so they are excluded from the lifecycle by Surefire and do not contribute to coverage. The coverage comes from the JUnit and Mockito unit tests only.

## Integration in the CI/CD pipeline
JaCoCo is configured in the `webapp/pom.xml` with three executions:
1. `prepare-agent` - attaches the JaCoCo agent to the JVM running the tests;
2. `report` (`test` phase) - generates the HTML and XML reports in `webapp/target/site/jacoco/`;
3. `jacoco-check` (`verify` phase) - fails the build if the criteria are not met.

The [`ci.yml`](../.github/workflows/ci.yml) workflow runs `mvn -B -ntp clean verify` in the `test` job, so the check is executed on any `push` and `pull request` action on the `dependability` branch. A fail stops the `security` and `build-docker` jobs.

The XML report is then uploaded on Codecov, which provides the badge in the [README](../README.md). A fail in Codecov loading never causes a fail in the pipeline, since the quality gate is the Maven check.

## Thresholds
The `jacoco-check` execution has one rule on the whole module (`BUNDLE`):

|`counter`|`LINE`|`CLASS`|
|---|---:|---:|
|covered ratio|70%|100%|

- **Line coverage (70%)**: requires the business logic to be tested, without forcing tests on trivial getters and Spring glue code that unit tests cannot reach;
- **Class coverage (100%)**: no class can be left untested. A high line average could hide an entire untested class, this is why `ApplicationCoverageTest` exists.

The branch coverage is not constrained.

## Analysis
The following results come from the JaCoCo report (`webapp/target/site/jacoco/index.html`), generated with `mvn -f webapp/pom.xml clean verify`:

|`metric`|result|
|---|---:|
|Line coverage|__ %|
|Branch coverage|__ %|
|Class coverage|100%|

- **Lowest coverage classes:** _to fill_
- **Methods not covered:** _to fill_

## Improvements
We identified the following improvements:
1. Add a `BRANCH` rule (75%) to the quality gate, validation and error branches can currently stay untested;
2. Raise the `LINE` threshold from 70% to 80% after fixing the lowest coverage classes;
3. Change the rule from `BUNDLE` to `PACKAGE`, so a well tested package cannot hide a weak one;
4. Test the uncovered methods, starting from the controllers' error paths and the entities' validation.