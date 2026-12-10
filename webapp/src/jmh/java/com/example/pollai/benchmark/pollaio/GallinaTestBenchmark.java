package com.example.pollai.benchmark.pollaio;

import com.example.pollai.pollaio.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GallinaTestBenchmark {

    private Gallina gallina;

    private Pollaio pollaio;

    @BeforeEach
    public void setup() {
        pollaio = new Pollaio();
        pollaio.setId(1L);
        gallina = new Gallina("Livorno", 6, 2000, pollaio);
    }

    @Test
    public void testCreateGallina() {
        assertNotNull(gallina);
        assertEquals("Livorno", gallina.getRazza());
        assertEquals(6, gallina.getEta());
        assertEquals(2000, gallina.getPeso());
        assertEquals(pollaio, gallina.getPollaio());
    }

    @Test
    public void testSetRazza() {
        gallina.setRazza("Brahma");
        assertEquals("Brahma", gallina.getRazza());
    }

    @Test
    public void testSetEta() {
        gallina.setEta(3);
        assertEquals(3, gallina.getEta());
    }

    @Test
    public void testSetPeso() {
        gallina.setPeso(5);
        assertEquals(5, gallina.getPeso());
    }

    @Test
    public void testSetPollaio() {
        Pollaio nuovoPollaio = new Pollaio();
        nuovoPollaio.setId(2L);
        gallina.setPollaio(nuovoPollaio);
        assertEquals(nuovoPollaio, gallina.getPollaio());
    }

    @org.openjdk.jmh.annotations.Measurement(iterations = 10, time = 3, timeUnit = java.util.concurrent.TimeUnit.SECONDS)
    @org.openjdk.jmh.annotations.Fork(3)
    @org.openjdk.jmh.annotations.BenchmarkMode(org.openjdk.jmh.annotations.Mode.AverageTime)
    @org.openjdk.jmh.annotations.OutputTimeUnit(java.util.concurrent.TimeUnit.NANOSECONDS)
    @org.openjdk.jmh.annotations.DynamicHalt(model = "oscnn")
    @org.openjdk.jmh.annotations.State(org.openjdk.jmh.annotations.Scope.Thread)
    public static class _Benchmark extends se.chalmers.ju2jmh.api.JU2JmhBenchmark {

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testCreateGallina() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testCreateGallina, this.description("testCreateGallina"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testSetRazza() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testSetRazza, this.description("testSetRazza"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testSetEta() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testSetEta, this.description("testSetEta"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testSetPeso() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testSetPeso, this.description("testSetPeso"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testSetPollaio() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testSetPollaio, this.description("testSetPollaio"));
        }

        @java.lang.Override
        public void before() throws java.lang.Throwable {
            super.before();
            this.implementation().setup();
        }

        private GallinaTestBenchmark implementation;

        @java.lang.Override
        public void createImplementation() throws java.lang.Throwable {
            this.implementation = new GallinaTestBenchmark();
        }

        @java.lang.Override
        public GallinaTestBenchmark implementation() {
            return this.implementation;
        }
    }
}
