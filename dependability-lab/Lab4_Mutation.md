# Lab 4: Mutation testing

We ran mutation testing using PiTest, verifying the quality of the test suite provided to the project, in other words if they actually detect bugs introduced in the code.

As documented in the [Lab1_CICD](Lab1_CICD.md) document, we also integrated the Pitest analysis in a dedicated Github workflow, started manually with `workflow_dispatch`.

## Classes to test
The testing was computed on all the classes of the `webapp` module.
This mutate all the classes in the [Lab4_Coverage](Lab4_Coverage.md) scope, allowing to verify weak tests cases to correct.

The 10 Selenium tests need the application running on `localhost:8080`, so they are excluded from the lifecycle by Surefire and do not contribute to coverage. The coverage comes from the JUnit and Mockito unit tests only.

## Configuration
We created a custom `pitest` profile in `webapp/pom.xml`, to only execute the mutation testing on explicit request.

We configured the profile as follows:
- `targetClasses`: `com.example.pollai.*`;
- `targetTests`: `com.example.pollai.*`;
- `excludedTestClasses`: the 10 Selenium tests;
- mutators and output format: `PIT defaults`.

### Quality Gate
|`metric`|minimum|
|---|---:|
|`Mutation score`|80%|
|`Line coverage`|80%|
|`Test strength`|80%|

We set the minimum coverage criteria for mutation testing to:
- **Mutation score (80%)**: at least 80% of the generated mutants must be killed;
- **Line coverage (80%)**: at least 80% of executable lines must be covered;
- **Test strength (80%)**: at least 80% of covered mutants must be killed.

## Analysis
The following results come from the PIT report (`webapp/target/pit-reports/index.html`), generated with `mvn -f webapp/pom.xml -Ppitest test-compile pitest:mutationCoverage`:

|`metric`|pre-fix|post-fix|
|---|---:|---:|
|Line coverage|98%|98%|
|Mutation score|84%|88%|
|Test stregth|86%|90%|
|Killed|236|245|
|Survived|39|30|
|No coverage|5|5|
|Timed out|0|0|

### Coverage limits (pre-fix)

**Survived mutants:**
The most frequent survivors are `VOID_METHOD_CALLS` (25) and `CONDITIONALS_BOUNDARY` (6);

**Areas with low mutation coverage:**
Areas with surviving or uncovered `VOID_METHOD_CALLS` need stronger assertions or Mockito `verify()` calls.

### Coverage limits (post-fix)

The updated tests killed 9 additional mutants, raising the mutation score from 84% to 88% and test strength from 86% to 90%. Line coverage remained at 98%.

The most frequent remaining survivors are `VOID_METHOD_CALLS` (24) and `CONDITIONALS_BOUNDARY` (2). There is also 1 surviving `BooleanTrueReturnValsMutator`, 2 `NullReturnValsMutator` mutants and 1 `MathMutator` mutant.

## Considerations and improvements

As already discussed in [Lab4_Coverage](Lab4_Coverage.md), we did not aim for 100% coverage: the quality gate was met by the coverage, but we used the pitest reports to:
- learn which methods miss input checks;
- improve the assertion on weak test methods;
- correct test methods with no assertions.
