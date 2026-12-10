# Lab 4: Mutation testing

We ran mutation testing on the `webapp` module with PIT 1.18.2 and `pitest-junit5-plugin` 1.2.2. PIT injects small faults (mutants) in the bytecode and re-runs the tests: a mutant is *killed* if a test fails, *survived* otherwise. This shows whether the tests actually detect bugs, while coverage only shows which lines they execute.

## Classes to test
The configuration is in the `pitest` profile of `webapp/pom.xml`:
- `targetClasses`: `com.example.pollai.*`;
- `targetTests`: `com.example.pollai.*`;
- `excludedTestClasses`: the 10 Selenium tests;
- mutators and output format: PIT defaults.

We mutate all the production classes, the same scope of [Lab4_Coverage](Lab4_Coverage.md), because services, controllers and entities contain the validation and business rules. This allows us to find the tests that execute code without really verifying it.

The Selenium tests are excluded because they need the application running on `localhost:8080`: PIT would see them fail on the unmutated code and stop the analysis.

In the root `pom.xml` PIT is declared with `<skip>true</skip>`, so it is not run on the other modules (`EurekaServer` produced errors). It only runs on `webapp` through the profile.

## Integration in the CI/CD pipeline
Mutation tests re-run the suite for every mutant, so they are too slow for every commit. They are not part of [`ci.yml`](../.github/workflows/ci.yml), but have a dedicated workflow, [`pitest.yml`](../.github/workflows/pitest.yml), started manually with `workflow_dispatch`.

It is composed of the following steps:
- checkout of the repository;
- configures JDK 21 Temurin (the same JDK version used in the project);
- runs the command: `mvn -B -ntp -f webapp/pom.xml -Ppitest test-compile pitest:mutationCoverage`;
- uploads `webapp/target/pit-reports` as the `pitest-report` artifact, even if the previous steps failed.

The `-Ppitest` profile is needed because the plugin configuration is not in the default build, which keeps `mvn verify` fast.

## Thresholds
We did not set `mutationThreshold` or `coverageThreshold`, the workflow only fails on execution errors. We made this choice because:
- the workflow is manual and not a merge gate;
- a threshold chosen before measuring the score would be arbitrary;
- the useful result is the list of survived mutants, which shows the missing assertions.

The quality gate for the tests remains the JaCoCo check of [Lab4_Coverage](Lab4_Coverage.md).

## Analysis
The following results come from the PIT report (`webapp/target/pit-reports/<timestamp>/index.html`):

|`metric`|result|
|---|---:|
|Mutation score|__ %|
|Killed|__|
|Survived|__|
|No coverage|__|
|Timed out|__|

- **Patterns in survived mutants:** _to fill_
- **Areas with low mutation coverage:** _to fill_

## Improvements
We identified the following improvements:
1. Kill the survived mutants, adding assertions on exact values and boundaries, and `verify()` on the Mockito mocks for the removed void calls;
2. Add boundary tests for hen weight and age and for the stock thresholds, where `CONDITIONALS_BOUNDARY` mutants usually survive;
3. Set `mutationThreshold` and `coverageThreshold` to 80% once the baseline score is known;
4. Run the workflow before each release.