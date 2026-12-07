package com.example.pollai.benchmark.magazzino;

import com.example.pollai.magazzino.*;

import com.example.pollai.utente.Utente;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;

public class MagazzinoTestBenchmark {

    @Test
    public void testMagazzinoConstructor() {
        Cibo cibo1 = new Cibo("Riso", 100, null);
        Farmaco farmaco1 = new Farmaco("Aspirina", 10, null);
        Magazzino magazzino = new Magazzino(Arrays.asList(farmaco1), Arrays.asList(cibo1), new Utente());
        assertNotNull(magazzino);
        assertEquals(1, magazzino.getFarmaci().size());
        assertEquals(1, magazzino.getCibo().size());
    }

    @Test
    public void testGetId() {
        Magazzino magazzino = new Magazzino();
        magazzino.setId(1L);
        assertEquals(1L, magazzino.getId());
    }

    @Test
    public void testSetFarmaci() {
        Magazzino magazzino = new Magazzino();
        Farmaco farmaco1 = new Farmaco("Aspirina", 10, magazzino);
        Farmaco farmaco2 = new Farmaco("Paracetamolo", 20, magazzino);
        magazzino.setFarmaci(Arrays.asList(farmaco1, farmaco2));
        assertEquals(2, magazzino.getFarmaci().size());
        assertTrue(magazzino.getFarmaci().contains(farmaco1));
        assertTrue(magazzino.getFarmaci().contains(farmaco2));
    }

    @Test
    public void testSetCibo() {
        Magazzino magazzino = new Magazzino();
        Cibo cibo1 = new Cibo("Riso", 100, magazzino);
        Cibo cibo2 = new Cibo("Pasta", 150, magazzino);
        magazzino.setCibo(Arrays.asList(cibo1, cibo2));
        assertEquals(2, magazzino.getCibo().size());
        assertTrue(magazzino.getCibo().contains(cibo1));
        assertTrue(magazzino.getCibo().contains(cibo2));
    }

    @Test
    public void testSetNotificaWithQuantityBetween200And400() {
        Magazzino magazzino = new Magazzino();
        Cibo cibo1 = new Cibo("Riso", 150, magazzino);
        Cibo cibo2 = new Cibo("Pasta", 100, magazzino);
        magazzino.addCibo(cibo1);
        magazzino.addCibo(cibo2);
        magazzino.setNotifica();
        assertEquals("We will soon run out of food supplies", magazzino.getNotifica().getAvvertimento());
    }

    @Test
    public void testSetNotificaWithQuantityGreaterThan400() {
        Magazzino magazzino = new Magazzino();
        Cibo cibo1 = new Cibo("Riso", 300, magazzino);
        Cibo cibo2 = new Cibo("Pasta", 200, magazzino);
        magazzino.addCibo(cibo1);
        magazzino.addCibo(cibo2);
        magazzino.setNotifica();
        assertEquals("Our food supplies are enough", magazzino.getNotifica().getAvvertimento());
    }

    @Test
    public void testSetNotificaWithQuantityLessThan200() {
        Magazzino magazzino = new Magazzino();
        Cibo cibo1 = new Cibo("Riso", 100, magazzino);
        magazzino.addCibo(cibo1);
        magazzino.setNotifica();
        assertEquals("We are running out of food supplies", magazzino.getNotifica().getAvvertimento());
    }

    @org.openjdk.jmh.annotations.Measurement(iterations = 10, time = 3, timeUnit = java.util.concurrent.TimeUnit.SECONDS)
    @org.openjdk.jmh.annotations.Fork(3)
    @org.openjdk.jmh.annotations.BenchmarkMode(org.openjdk.jmh.annotations.Mode.AverageTime)
    @org.openjdk.jmh.annotations.OutputTimeUnit(java.util.concurrent.TimeUnit.NANOSECONDS)
    @org.openjdk.jmh.annotations.DynamicHalt(model = "oscnn")
    @org.openjdk.jmh.annotations.State(org.openjdk.jmh.annotations.Scope.Thread)
    public static class _Benchmark extends se.chalmers.ju2jmh.api.JU2JmhBenchmark {

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testMagazzinoConstructor() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testMagazzinoConstructor, this.description("testMagazzinoConstructor"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testGetId() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testGetId, this.description("testGetId"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testSetFarmaci() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testSetFarmaci, this.description("testSetFarmaci"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testSetCibo() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testSetCibo, this.description("testSetCibo"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testSetNotificaWithQuantityBetween200And400() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testSetNotificaWithQuantityBetween200And400, this.description("testSetNotificaWithQuantityBetween200And400"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testSetNotificaWithQuantityGreaterThan400() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testSetNotificaWithQuantityGreaterThan400, this.description("testSetNotificaWithQuantityGreaterThan400"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testSetNotificaWithQuantityLessThan200() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testSetNotificaWithQuantityLessThan200, this.description("testSetNotificaWithQuantityLessThan200"));
        }

        private MagazzinoTestBenchmark implementation;

        @java.lang.Override
        public void createImplementation() throws java.lang.Throwable {
            this.implementation = new MagazzinoTestBenchmark();
        }

        @java.lang.Override
        public MagazzinoTestBenchmark implementation() {
            return this.implementation;
        }
    }
}
