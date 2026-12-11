# Lab 4: Coverage

We measured the code coverage with JaCoCo, and used it as a quality gate for the CI/CD pipeline.

As documented in the [Lab1_CICD](Lab1_CICD.md) document, we also integrated the Jacoco analysis in automated Github workflows.

## Classes to test
The coverage was computed on all the classes of the `webapp` module.
This module contains services, controllers and entities that manage the business logic of the app.

The `DAO`, `DTO` interfaces and `Config` have no executable code, so we configured JaCoCo to exclude them from the analysis.

The 10 Selenium tests need the application running on `localhost:8080`, so they are excluded from the lifecycle by Surefire and do not contribute to coverage. The coverage comes from the JUnit and Mockito unit tests only.

## Configuration
JaCoCo is configured in the `webapp/pom.xml` with three executions:
1. `prepare-agent` - attaches the JaCoCo agent to the JVM running the tests;
2. `report` (`test` phase) - generates the HTML and XML reports in `webapp/target/site/jacoco/`;
3. `jacoco-check` (`verify` phase) - fails the build if the coverage criteria are not met.

### Quality Gate
|`metric`|minimum|
|---|---:|
|`LINE`|80%|
|`BRANCH`|75%|
|`CLASS`|100%|

We set the minimum coverage criteria for test cases to:
- **Line coverage (80%)**: at least 80% of statements need to be reached by tests;
- **Branch coverage (75%)**: at least 75% of branches need to be reached by tests;
- **Class coverage (100%)**: no class can be left untested.

The XML report is then uploaded on Codecov, which provides the badge in the [README](../README.md).

## Analysis
The following results come from the JaCoCo report (`webapp/target/site/jacoco/index.html`), generated with `mvn -f webapp/pom.xml clean verify`:

|`metric`|result|
|---|---:|
|Line coverage|96%|
|Branch coverage|83%|
|Class coverage|100%|

### Coverage limits
**Lowest line coverage classes:**
- `PollAiApplication.java`: **58%**.

**Lowest branch coverage classes:**
- `MagazzinoService.java`: **62%**;
- `Pollaio.java`: **71%**;
- `UtenteController.java`: **75%**;
- `UtenteService.java`: **75%**.

**Methods not covered:** 
- `main(String[])` in `PollAiApplication.java`.

## Considerations and Future improvements

We did not aim for 100% coverage: the quality gate was met by the coverage, and the remaining gaps are documented by the Jacoco report for future improvements.