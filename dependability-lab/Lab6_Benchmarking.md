# Lab 6: Benchmarking
We developed a Microbenchmark harness with JMH for the `webapp` module. All benchmarks use AMBER warmups.
## Performance-critical methods
The following methods of `ProduzioneService.java` were identified as performance-critical and implemented manually in `ProduzioneBenchmark.java`:
- `createProduzione()`      -   creates the production record and links it to the coop.
- `aggiornaUovaGiorno()`    -   called every time the program records the eggs for the day.
- `getProduzionePeriodo()`  -   depends heavily on the amount of data, it fetches all daily values and sums them.
All three methods are called by `ProduzioneController` at every request on the production page.
## Configurations
### Benchmark
We configured the class with the following annotations:
- `@BenchmarkMode(Mode.AverageTime)` and `@OutputTimeUnit(TimeUnit.NANOSECONDS)`: average time per operation, in nanoseconds;
- `@Measurement(iterations = 10, time = 3)`: 10 measurement iterations of 3 seconds each;
- `@Fork(3)`: 3 separate forks per benchmark;
- `@DynamicHalt(model = "oscnn")`: delegates the warmup steps to AMBER dynamic halting with the `oscnn` model;
- `@State(Scope.Thread)`, with `@Param({"10", "100", "1000", "10000"})` for the number of daily values returned for the period.
To measure only the service logic, `ProduzioneDAO` has been replaced by a `java.lang.reflect.Proxy` stub, eliminating the Mockito latency.
The `produzione` and `pollaio` objects are recreated before each invocation using the annotation `@Setup(Level.Invocation)`.
### AMBER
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
### ProduzioneBenchmark - Manual
After running the `ProduzioneBenchmark.java`, we identified `getProduzionePeriodo()` as the only and biggest bottleneck, its average time per operation grows linearly with the number of elements:

|`numeroElementi`|10|100|1000|10000|
|---|---:|---:|---:|---:|
|`createProduzione()`|22.51|22.56|22.64|22.63|
|`aggiornaUovaGiorno()`|28.27|28.04|28.46|28.66|
|`getProduzionePeriodo()`|23.94|57.91|369.18|3496.74|
#### Bottleneck fix
The bottleneck was the in-code sum of the daily values. We moved the sum to the database and re-ran the benchmark:

|`numeroElementi`|10|100|1000|10000|
|---|---:|---:|---:|---:|
|`getProduzionePeriodo()`|20.25|20.23|20.24|20.10|

#### JMH warmups vs AMBER
We compared two approaches on `ProduzioneBenchmark.java`, replicating the same environment.

JMH with default warmup settings finished in a shorter total time (48:33 min against 10:15 h for AMBER), but registered generally higher average time per operation (about +10% on average) and a much bigger margin of error (1-10% against 0.5% for AMBER).
## JU2JMH
We used JU2JMH to automatically generate JMH tests using the project's JUnit suite.

Of the 126 generated benchmarks, we report the results of the performance-critical classes:
- `ProduzioneCoverageTestBenchmark.java`
- `MagazzinoServiceTestBenchmark.java`
JU2JMH tests have to setup Mockito each iteration, contributing heavily to the measured times.

**N.B:** JU2JMH replicates the visibility of the original test classes, so each benchmark has to be manually set `public` to run.
### ProduzioneCoverageTestBenchmark - JU2JMH
We manually added parameters to roughly compare with the manual benchmark results.

|`numeroElementi`|10|100|1000|10000|
|---|---:|---:|---:|---:|
|`createsProduction...()`|52515.03|53570.35|53264.50|53079.10|
|`predictionStoresAndReturns...()`|31532.71|32777.56|33483.83|31936.89|
|`productionStoresDailyEggCounts...()`|32851.68|33371.07|33823.95|46510.56|
|`updatesDailyEggCount...()`|63985.35|64723.11|65281.27|65317.45|

### MagazzinoServiceTestBenchmark - JU2JMH
|`metodo`|ns/op|
|---|---:|
|`testAddCibo()`|77022.65|
|`testAddFarmaco()`|76060.64|
|`testCreateMagazzino()`|79406.66|
|`testModificaCibo()`|96459.20|
|`testModificaCiboException()`|102467.34|
|`testModificaCiboWithNegativeQuantity()`|78463.48|
|`testModificaFarmaco()`|96469.51|
|`testModificaFarmacoException()`|104156.74|
|`testModificaFarmacoWithNegativeQuantity()`|78414.48|
|`testRemoveCibo()`|91361.85|
|`testRemoveCiboException()`|107904.13|
|`testRemoveFarmaco()`|88990.47|
|`testRemoveFarmacoException()`|107590.22|