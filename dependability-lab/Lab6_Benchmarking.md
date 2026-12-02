# Lab 6: Benchmarking

We developed a Microbenchmark harness with JMH for the `webapp` module, testing the average time per operation as the performance metric. All benchmarks are executed with configured AMBER warmups.

## Performance-critical methods

The following methods of `ProduzioneService.java` were identified as performance-critical and implemented manually in `ProduzioneBenchmark.java`:
- `createProduzione()`      -   creates the production record and links it to the coop.
- `aggiornaUovaGiorno()`    -   called everytime the program records the eggs for the day.
- `getProduzionePeriodo()`  -   depends heavily on the amount of data, it fetches all daily values and sums them.

All three methods are called by `ProduzioneController` at every request on the production page.

### Benchmark configuration

We configured the class with the following annotations:
- `@BenchmarkMode(Mode.AverageTime)` and `@OutputTimeUnit(TimeUnit.NANOSECONDS)`: the benchmark measures average time per operation, in nanoseconds;
- `@Measurement(iterations = 10, time = 3)`: 10 measurement iterations of 3 seconds each;
- `@Fork(3)`: each benchmark is run in 3 separate forks;
- `@DynamicHalt(model = "oscnn")`: delegates the warmup steps to AMBER dynamic halting with the `oscnn` model;
- `@State(Scope.Thread)`, with `@Param({"10", "100", "1000", "10000"})` for the number of daily values returned for the period.

To measure only the service logic, `ProduzioneDAO` has been replaced by a `java.lang.reflect.Proxy` stub, eliminating the database latency.
The `produzione` and `pollaio` objects are recreated before each invocation using the annotation `@Setup(Level.Invocation)`.

## JU2JMH

We used JU2JMH to automatically populate JMH tests.
Using the JUnit test suite of the project, we generated the following benchmark classes:
- `TODO`

## AMBER configuration

We created a dedicated profile for JMH test execution, it can be activated with the lifecycle command `mvn -Pamber test-compile exec:exec`.

The lifecycle requires a running AMBER environment on the system, in order:
1. Install AMBER into the Maven local repository from the dedicated lib.
```bash
mvn install:install-file -Dfile=libs/jmh-core-1.37-all.jar \
    -DgroupId=org.openjdk.jmh \
    -DartifactId=jmh-core \
    -Dversion=1.37-extended \
    -Dpackaging=jar
```
2. Install `jpt-service` in the AMBER working directory.
3. Start the AMBER environment.
```bash
cd jpt-service
.\.venv\Scripts\Activate.ps1
python service.py
```
4. Start the lifecycle from the `webapp` directory.


## Analysis

After running the `ProduzioneBenchmark.java`, we identified `getProduzionePeriodo()` as the only and biggest bottleneck, its average time per operation grows linearly with the number of elements:

| `numeroElementi` | 10 | 100 | 1000 | 10000 |
|---|---:|---:|---:|---:|
| `createProduzione()` | 22.51 | 22.56 | 22.64 | 22.63 |
| `aggiornaUovaGiorno()` | 28.27 | 28.04 | 28.46 | 28.66 |
| `getProduzionePeriodo()` | 23.94 | 57.91 | 369.18 | 3496.74 |


### Bottleneck fix

The bottleneck was caused by how the code handled the sum of the daily values.
We moved the sum to the database and run the `ProduzioneBenchmark.java` one more time:

| `numeroElementi` | 10 | 100 | 1000 | 10000 |
|---|---:|---:|---:|---:|
| `getProduzionePeriodo()` | 20.25 | 20.23 | 20.24 | 20.10 |

### JMH warmups vs AMBER
We compared two approaches on `ProduzioneBenchmark.java`, using the same parameters for both methods.

JMH with default warmup settings finished in a shorter total time (48:33 min against to 10:15 h for AMBER), but registered generally higher average time per operation (about +10% on average) and a much bigger margin of error (1-10% against 0.5% for AMBER).