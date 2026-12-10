package com.example.pollai.benchmark.utente;

import com.example.pollai.utente.*;

import com.example.pollai.magazzino.Magazzino;
import com.example.pollai.pollaio.Pollaio;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UtenteTestBenchmark {

    @Test
    public void testGetId() {
        Utente utente = new Utente();
        utente.setId(1L);
        assertEquals(1L, utente.getId());
    }

    @Test
    public void testGetNome() {
        Utente utente = new Utente();
        utente.setNome("Mario");
        assertEquals("Mario", utente.getNome());
    }

    @Test
    public void testGetCognome() {
        Utente utente = new Utente();
        utente.setCognome("Rossi");
        assertEquals("Rossi", utente.getCognome());
    }

    @Test
    public void testGetPhone_number() {
        Utente utente = new Utente();
        utente.setPhone_number("3485126493");
        assertEquals("3485126493", utente.getPhone_number());
    }

    @Test
    public void testGetRasvsl() {
        Utente utente = new Utente();
        utente.setRasvsl(true);
        assertEquals(true, utente.getRasvsl());
    }

    @Test
    public void testGetPIVA() {
        Utente utente = new Utente();
        utente.setPIVA("1234567890");
        assertEquals("1234567890", utente.getPIVA());
    }

    @Test
    public void testGetEmail() {
        Utente utente = new Utente();
        utente.setEmail("mario.rossi@example.com");
        assertEquals("mario.rossi@example.com", utente.getEmail());
    }

    @Test
    public void testGetPassword() {
        Utente utente = new Utente();
        utente.setPassword("Sup3rm@n!");
        assertEquals("Sup3rm@n!", utente.getPassword());
    }

    @Test
    public void testGetPollaio() {
        Utente utente = new Utente();
        Pollaio pollaio = new Pollaio();
        utente.setPollaio(pollaio);
        assertEquals(pollaio, utente.getPollaio());
    }

    @Test
    public void testGetMagazzino() {
        Utente utente = new Utente();
        Magazzino magazzino = new Magazzino();
        utente.setMagazzino(magazzino);
        assertEquals(magazzino, utente.getMagazzino());
    }

    @Test
    public void testToString() {
        Utente utente = new Utente();
        utente.setNome("Mario");
        utente.setCognome("Rossi");
        utente.setPhone_number("3485126493");
        utente.setRasvsl(true);
        utente.setPassword("Sup3rm@n!");
        utente.setPIVA("12345678901");
        utente.setEmail("mario.rossi@example.com");
        // Valore atteso per il toString
        String expected = "User{nome='Mario', cognome='Rossi', phone_number='3485126493', rasvsl=true, password='Sup3rm@n!', pIVA='12345678901', email='mario.rossi@example.com'}";
        // Verifica che il toString restituisca la stringa attesa
        assertEquals(expected, utente.toString());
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
        public void benchmark_testGetNome() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testGetNome, this.description("testGetNome"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testGetCognome() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testGetCognome, this.description("testGetCognome"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testGetPhone_number() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testGetPhone_number, this.description("testGetPhone_number"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testGetRasvsl() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testGetRasvsl, this.description("testGetRasvsl"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testGetPIVA() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testGetPIVA, this.description("testGetPIVA"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testGetEmail() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testGetEmail, this.description("testGetEmail"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testGetPassword() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testGetPassword, this.description("testGetPassword"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testGetPollaio() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testGetPollaio, this.description("testGetPollaio"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testGetMagazzino() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testGetMagazzino, this.description("testGetMagazzino"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testToString() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testToString, this.description("testToString"));
        }

        private UtenteTestBenchmark implementation;

        @java.lang.Override
        public void createImplementation() throws java.lang.Throwable {
            this.implementation = new UtenteTestBenchmark();
        }

        @java.lang.Override
        public UtenteTestBenchmark implementation() {
            return this.implementation;
        }
    }
}
