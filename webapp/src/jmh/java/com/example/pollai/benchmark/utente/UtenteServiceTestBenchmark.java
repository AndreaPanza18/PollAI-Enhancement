package com.example.pollai.benchmark.utente;

import com.example.pollai.utente.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.util.Optional;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class UtenteServiceTestBenchmark {

    @Mock
    private UtenteDAO utenteDAO;

    @InjectMocks
    private UtenteService utenteService;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testSaveUtente() {
        Utente utente = new Utente();
        utente.setNome("Mario");
        utente.setEmail("mario@example.com");
        String password = "Sup3rm@n!";
        when(utenteDAO.save(any(Utente.class))).thenReturn(utente);
        Utente savedUtente = utenteService.saveUtente(utente, password);
        assertNotEquals(password, savedUtente.getPassword());
        assertTrue(savedUtente.getPassword().startsWith("$2a$"));
        verify(utenteDAO, times(1)).save(utente);
    }

    @Test
    public void testGetAllUtenti() {
        List<Utente> utenti = List.of(new Utente(), new Utente());
        when(utenteDAO.findAll()).thenReturn(utenti);
        List<Utente> result = utenteService.getAllUtenti();
        assertEquals(2, result.size());
        verify(utenteDAO, times(1)).findAll();
    }

    @Test
    public void testGetUtenteByID() {
        Utente utente = new Utente();
        utente.setId(1L);
        when(utenteDAO.findById(1L)).thenReturn(Optional.of(utente));
        Optional<Utente> result = utenteService.getUtenteById(1L);
        assertTrue(result.isPresent());
        assertEquals(1L, result.get().getId());
        verify(utenteDAO, times(1)).findById(1L);
    }

    @Test
    public void testAutenticazione() {
        Utente utente = new Utente();
        utente.setEmail("mario.rossi@example.com");
        utente.setPassword(UtenteService.hashPassword("Sup3rm@n!"));
        when(utenteDAO.findByEmail("mario.rossi@example.com")).thenReturn(Optional.of(utente));
        Optional<Utente> result = utenteService.autenticazione(utente.getEmail(), "Sup3rm@n!");
        assertTrue(result.isPresent());
        assertEquals("mario.rossi@example.com", result.get().getEmail());
        verify(utenteDAO, times(1)).findByEmail("mario.rossi@example.com");
    }

    @Test
    public void testAutenticazionePasswordErrata() {
        Utente utente = new Utente();
        utente.setEmail("mario.rossi@example.com");
        utente.setPassword(UtenteService.hashPassword("Sup3rm@n!"));
        when(utenteDAO.findByEmail("mario.rossi@example.com")).thenReturn(Optional.of(utente));
        Optional<Utente> result = utenteService.autenticazione(utente.getEmail(), "PasswordSbagliata!");
        assertTrue(result.isEmpty());
        verify(utenteDAO, times(1)).findByEmail("mario.rossi@example.com");
    }

    @Test
    public void testDeleteUtente() {
        utenteService.deleteUtente(1L);
        // Verifica che il metodo deleteById sia stato chiamato
        verify(utenteDAO, times(1)).deleteById(1L);
    }

    @org.openjdk.jmh.annotations.Measurement(iterations = 10, time = 3, timeUnit = java.util.concurrent.TimeUnit.SECONDS)
    @org.openjdk.jmh.annotations.Fork(3)
    @org.openjdk.jmh.annotations.BenchmarkMode(org.openjdk.jmh.annotations.Mode.AverageTime)
    @org.openjdk.jmh.annotations.OutputTimeUnit(java.util.concurrent.TimeUnit.NANOSECONDS)
    @org.openjdk.jmh.annotations.DynamicHalt(model = "oscnn")
    @org.openjdk.jmh.annotations.State(org.openjdk.jmh.annotations.Scope.Thread)
    public static class _Benchmark extends se.chalmers.ju2jmh.api.JU2JmhBenchmark {

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testSaveUtente() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testSaveUtente, this.description("testSaveUtente"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testGetAllUtenti() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testGetAllUtenti, this.description("testGetAllUtenti"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testGetUtenteByID() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testGetUtenteByID, this.description("testGetUtenteByID"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testAutenticazione() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testAutenticazione, this.description("testAutenticazione"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testAutenticazionePasswordErrata() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testAutenticazionePasswordErrata, this.description("testAutenticazionePasswordErrata"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testDeleteUtente() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testDeleteUtente, this.description("testDeleteUtente"));
        }

        @java.lang.Override
        public void before() throws java.lang.Throwable {
            super.before();
            this.implementation().setup();
        }

        private UtenteServiceTestBenchmark implementation;

        @java.lang.Override
        public void createImplementation() throws java.lang.Throwable {
            this.implementation = new UtenteServiceTestBenchmark();
        }

        @java.lang.Override
        public UtenteServiceTestBenchmark implementation() {
            return this.implementation;
        }
    }
}
