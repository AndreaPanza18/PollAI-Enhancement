package com.example.pollai.benchmark.pollaio;

import com.example.pollai.pollaio.*;

import com.example.pollai.utente.Utente;
import com.example.pollai.utente.UtenteService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class PollaioControllerTestBenchmark {

    @InjectMocks
    private PollaioController pollaioController;

    @Mock
    private PollaioService pollaioService;

    @Mock
    private UtenteService utenteService;

    @Mock
    private HttpSession session;

    @Mock
    private HttpServletRequest request;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testPollaio() {
        Utente utente = new Utente();
        utente.setId(1L);
        Pollaio pollaio = new Pollaio();
        utente.setPollaio(pollaio);
        when(session.getAttribute("user")).thenReturn(utente);
        when(utenteService.getUtenteById(1L)).thenReturn(java.util.Optional.of(utente));
        String result = pollaioController.Pollaio(session);
        assertEquals("pollaio", result);
        verify(session, times(1)).setAttribute("user", utente);
    }

    @Test
    public void testPollaioWithUserWithoutPollaio() {
        Utente utente = new Utente();
        utente.setId(1L);
        when(session.getAttribute("user")).thenReturn(utente);
        when(utenteService.getUtenteById(1L)).thenReturn(java.util.Optional.of(utente));
        when(pollaioService.createPollaio(utente)).thenReturn(new Pollaio());
        String result = pollaioController.Pollaio(session);
        assertEquals("pollaio", result);
        verify(session, times(1)).setAttribute("user", utente);
        verify(pollaioService, times(1)).createPollaio(utente);
    }

    @Test
    public void testPollaioWithUserNotLogged() {
        when(session.getAttribute("user")).thenReturn(null);
        String result = pollaioController.Pollaio(session);
        assertEquals("login", result);
        verify(pollaioService, never()).createPollaio(any());
    }

    @Test
    public void testAddGallina_Success_pc() {
        Utente utente = new Utente();
        utente.setId(1L);
        Pollaio pollaio = new Pollaio();
        utente.setPollaio(pollaio);
        when(session.getAttribute("user")).thenReturn(utente);
        when(utenteService.getUtenteById(anyLong())).thenReturn(Optional.of(utente));
        when(request.getHeader("Referer")).thenReturn("http://example.com");
        Gallina gallina = new Gallina("Livornese", 2, 3, pollaio);
        when(pollaioService.addGallina(any(Pollaio.class), any(Gallina.class))).thenReturn(pollaio);
        String viewName = pollaioController.inserisciGallina(session, "Livornese", 2, 3, request);
        assertEquals("redirect:http://example.com", viewName);
        verify(pollaioService, times(1)).addGallina(eq(pollaio), any(Gallina.class));
        verify(session, times(1)).setAttribute("user", utente);
    }

    @Test
    public void testAddGallinaWithUserWithoutPollaio() {
        Utente utente = new Utente();
        utente.setId(1L);
        utente.setPollaio(null);
        when(session.getAttribute("user")).thenReturn(utente);
        when(utenteService.getUtenteById(1L)).thenReturn(java.util.Optional.of(utente));
        when(pollaioService.createPollaio(utente)).thenReturn(new Pollaio());
        String view = pollaioController.Pollaio(session);
        assertEquals("pollaio", view);
        verify(pollaioService).createPollaio(utente);
    }

    @Test
    public void testAddGallinaWithUserNotLogged() {
        when(session.getAttribute("user")).thenReturn(null);
        when(request.getHeader("Referer")).thenReturn("http://example.com");
        String viewName = pollaioController.inserisciGallina(session, "Livornese", 6, 2000, request);
        assertEquals("login", viewName);
        verify(pollaioService, never()).addGallina(any(Pollaio.class), any(Gallina.class));
    }

    @Test
    public void testRemoveGallina_Success_pc() {
        Utente utente = new Utente();
        utente.setId(1L);
        Pollaio pollaio = new Pollaio();
        Gallina gallina = new Gallina("Razza1", 2, 3, pollaio);
        gallina.setId(1L);
        pollaio.addGallina(gallina);
        utente.setPollaio(pollaio);
        when(session.getAttribute("user")).thenReturn(utente);
        when(utenteService.getUtenteById(anyLong())).thenReturn(Optional.of(utente));
        when(request.getHeader("Referer")).thenReturn("http://example.com");
        when(pollaioService.removeGallina(eq(pollaio), eq(gallina))).thenReturn(pollaio);
        String viewName = pollaioController.rimuoviGallina(1L, session, request);
        assertEquals("redirect:http://example.com", viewName);
        verify(pollaioService, times(1)).removeGallina(eq(pollaio), eq(gallina));
        verify(session, times(1)).setAttribute("user", utente);
    }

    @Test
    public void testRemoveGallinaWithUserWithoutPollaio() {
        Utente utente = new Utente();
        utente.setId(1L);
        when(session.getAttribute("user")).thenReturn(utente);
        when(utenteService.getUtenteById(anyLong())).thenReturn(Optional.of(utente));
        String viewName = pollaioController.rimuoviGallina(1L, session, request);
        assertEquals("pollaio", viewName);
    }

    @Test
    public void testRemoveGallinaWithUserNotLogged() {
        when(session.getAttribute("user")).thenReturn(null);
        String viewName = pollaioController.rimuoviGallina(1L, session, request);
        assertEquals("login", viewName);
    }

    @org.openjdk.jmh.annotations.Measurement(iterations = 10, time = 3, timeUnit = java.util.concurrent.TimeUnit.SECONDS)
    @org.openjdk.jmh.annotations.Fork(3)
    @org.openjdk.jmh.annotations.BenchmarkMode(org.openjdk.jmh.annotations.Mode.AverageTime)
    @org.openjdk.jmh.annotations.OutputTimeUnit(java.util.concurrent.TimeUnit.NANOSECONDS)
    @org.openjdk.jmh.annotations.DynamicHalt(model = "oscnn")
    @org.openjdk.jmh.annotations.State(org.openjdk.jmh.annotations.Scope.Thread)
    public static class _Benchmark extends se.chalmers.ju2jmh.api.JU2JmhBenchmark {

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testPollaio() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testPollaio, this.description("testPollaio"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testPollaioWithUserWithoutPollaio() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testPollaioWithUserWithoutPollaio, this.description("testPollaioWithUserWithoutPollaio"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testPollaioWithUserNotLogged() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testPollaioWithUserNotLogged, this.description("testPollaioWithUserNotLogged"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testAddGallina_Success_pc() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testAddGallina_Success_pc, this.description("testAddGallina_Success_pc"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testAddGallinaWithUserWithoutPollaio() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testAddGallinaWithUserWithoutPollaio, this.description("testAddGallinaWithUserWithoutPollaio"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testAddGallinaWithUserNotLogged() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testAddGallinaWithUserNotLogged, this.description("testAddGallinaWithUserNotLogged"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testRemoveGallina_Success_pc() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testRemoveGallina_Success_pc, this.description("testRemoveGallina_Success_pc"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testRemoveGallinaWithUserWithoutPollaio() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testRemoveGallinaWithUserWithoutPollaio, this.description("testRemoveGallinaWithUserWithoutPollaio"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testRemoveGallinaWithUserNotLogged() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testRemoveGallinaWithUserNotLogged, this.description("testRemoveGallinaWithUserNotLogged"));
        }

        @java.lang.Override
        public void before() throws java.lang.Throwable {
            super.before();
            this.implementation().setUp();
        }

        private PollaioControllerTestBenchmark implementation;

        @java.lang.Override
        public void createImplementation() throws java.lang.Throwable {
            this.implementation = new PollaioControllerTestBenchmark();
        }

        @java.lang.Override
        public PollaioControllerTestBenchmark implementation() {
            return this.implementation;
        }
    }
}
