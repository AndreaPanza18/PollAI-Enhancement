package com.example.pollai.benchmark.magazzino;

import com.example.pollai.magazzino.*;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FarmacoTestBenchmark {

    @Test
    public void testGetId() {
        Farmaco farmaco = new Farmaco("Aspirina", 100, null);
        farmaco.setId(1L);
        assertEquals(1L, farmaco.getId());
    }

    @Test
    public void testGetTipo() {
        Farmaco farmaco = new Farmaco("Aspirina", 100, null);
        assertEquals("Aspirina", farmaco.getTipo());
    }

    @Test
    public void testSetTipo() {
        Farmaco farmaco = new Farmaco();
        farmaco.setTipo("Ibuprofene");
        assertEquals("Ibuprofene", farmaco.getTipo());
    }

    @Test
    public void testGetMagazzino() {
        Magazzino magazzino = new Magazzino();
        Farmaco farmaco = new Farmaco("Aspirina", 100, magazzino);
        assertEquals(magazzino, farmaco.getMagazzino());
    }

    @org.openjdk.jmh.annotations.Measurement(iterations = 10, time = 3, timeUnit = java.util.concurrent.TimeUnit.SECONDS)
    @org.openjdk.jmh.annotations.Fork(3)
    @org.openjdk.jmh.annotations.BenchmarkMode(org.openjdk.jmh.annotations.Mode.AverageTime)
    @org.openjdk.jmh.annotations.OutputTimeUnit(java.util.concurrent.TimeUnit.NANOSECONDS)
    @org.openjdk.jmh.annotations.DynamicHalt(model = "oscnn")
    @org.openjdk.jmh.annotations.State(org.openjdk.jmh.annotations.Scope.Thread)
    public static class _Benchmark extends se.chalmers.ju2jmh.api.JU2JmhBenchmark {

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testGetId() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testGetId, this.description("testGetId"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testGetTipo() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testGetTipo, this.description("testGetTipo"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testSetTipo() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testSetTipo, this.description("testSetTipo"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testGetMagazzino() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testGetMagazzino, this.description("testGetMagazzino"));
        }

        private FarmacoTestBenchmark implementation;

        @java.lang.Override
        public void createImplementation() throws java.lang.Throwable {
            this.implementation = new FarmacoTestBenchmark();
        }

        @java.lang.Override
        public FarmacoTestBenchmark implementation() {
            return this.implementation;
        }
    }
}
