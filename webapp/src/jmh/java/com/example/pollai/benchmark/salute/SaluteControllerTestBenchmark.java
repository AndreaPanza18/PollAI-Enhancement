package com.example.pollai.benchmark.salute;

import com.example.pollai.salute.*;

import com.example.pollai.pollaio.Gallina;
import com.example.pollai.pollaio.Pollaio;
import com.example.pollai.utente.Utente;
import com.example.pollai.utente.UtenteService;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import java.util.ArrayList;
import java.util.Map;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SaluteControllerTestBenchmark {

    @InjectMocks
    private SaluteController saluteController;

    @Mock
    private UtenteService utenteService;

    @Mock
    private Model model;

    @Mock
    private HttpSession session;

    private Utente utente;

    private Pollaio pollaio;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        pollaio = new Pollaio();
        utente = new Utente();
        utente.setPollaio(pollaio);
        pollaio.setUtente(utente);
    }

    @Test
    public void testSalute() {
        Utente utente = new Utente();
        Pollaio pollaio = new Pollaio();
        utente.setId(1L);
        utente.setNome("User");
        pollaio.setQuantity(1);
        utente.setPollaio(pollaio);
        when(session.getAttribute("user")).thenReturn(utente);
        when(utenteService.getUtenteById(anyLong())).thenReturn(Optional.of(utente));
        doNothing().when(session).setAttribute("user", utente);
        String viewName = saluteController.salute(session);
        assertEquals("gestione-salute", viewName);
        verify(session, times(1)).setAttribute("user", utente);
    }

    @Test
    public void testSaluteWithUserNotLogged() {
        when(session.getAttribute("user")).thenReturn(null);
        String viewName = saluteController.salute(session);
        assertEquals("login", viewName);
        verify(session, never()).setAttribute(eq("user"), any());
    }

    @Test
    public void testSaluteWithUserWithoutHens() {
        Utente utente = new Utente();
        Pollaio pollaio = new Pollaio();
        utente.setId(1L);
        utente.setNome("User");
        pollaio.setQuantity(0);
        utente.setPollaio(pollaio);
        when(session.getAttribute("user")).thenReturn(utente);
        when(utenteService.getUtenteById(anyLong())).thenReturn(Optional.of(utente));
        String viewName = saluteController.salute(session);
        assertEquals("configura-pollaio", viewName);
    }

    @Test
    public void testSaluteWithUserWithoutPollaio() {
        Utente utente = new Utente();
        utente.setId(1L);
        utente.setNome("User");
        utente.setPollaio(null);
        when(session.getAttribute("user")).thenReturn(utente);
        when(utenteService.getUtenteById(anyLong())).thenReturn(Optional.of(utente));
        String viewName = saluteController.salute(session);
        assertEquals("configura-pollaio", viewName);
    }

    @Test
    public void testRichiediConsiglioHealthyWeight() {
        Utente utente = new Utente();
        Pollaio pollaio = mock(Pollaio.class);
        utente.setId(1L);
        utente.setNome("User");
        utente.setPollaio(pollaio);
        pollaio.setGalline(new ArrayList<>());
        when(session.getAttribute("user")).thenReturn(utente);
        Gallina gallina = new Gallina();
        gallina.setPeso(2000);
        when(pollaio.getGallinaByid(1)).thenReturn(Optional.of(gallina));
        ResponseEntity<Map<String, String>> viewName = saluteController.richiediConsiglio("1", session);
        assertEquals(viewName.getBody().get("message"), "The hen is in good health.");
    }

    @Test
    public void testRichiediConsiglioUnhealthyWeight() {
        Utente utente = new Utente();
        Pollaio pollaio = mock(Pollaio.class);
        utente.setId(1L);
        utente.setNome("User");
        utente.setPollaio(pollaio);
        pollaio.setGalline(new ArrayList<>());
        when(session.getAttribute("user")).thenReturn(utente);
        Gallina gallina = new Gallina();
        gallina.setPeso(1000);
        when(pollaio.getGallinaByid(1)).thenReturn(Optional.of(gallina));
        ResponseEntity<Map<String, String>> viewName = saluteController.richiediConsiglio("1", session);
        assertEquals(viewName.getBody().get("message"), "The hen is not in good health.");
    }

    @Test
    public void testRichiediConsiglioOverweight() {
        Utente utente = new Utente();
        Pollaio pollaio = mock(Pollaio.class);
        utente.setId(1L);
        utente.setNome("User");
        utente.setPollaio(pollaio);
        pollaio.setGalline(new ArrayList<>());
        when(session.getAttribute("user")).thenReturn(utente);
        Gallina gallina = new Gallina();
        gallina.setPeso(3000);
        when(pollaio.getGallinaByid(1)).thenReturn(Optional.of(gallina));
        ResponseEntity<Map<String, String>> viewName = saluteController.richiediConsiglio("1", session);
        assertEquals(viewName.getBody().get("message"), "The hen is not in good health.");
    }

    @Test
    public void testRichiediConsiglioNullHen() {
        Utente utente = new Utente();
        Pollaio pollaio = mock(Pollaio.class);
        utente.setId(1L);
        utente.setNome("User");
        utente.setPollaio(pollaio);
        pollaio.setGalline(new ArrayList<>());
        when(session.getAttribute("user")).thenReturn(utente);
        when(pollaio.getGallinaByid(1)).thenReturn(Optional.empty());
        ResponseEntity<Map<String, String>> viewName = saluteController.richiediConsiglio("1", session);
        assertEquals(viewName.getBody().get("message"), "Hen with ID " + "1" + " not found.");
    }

    @org.openjdk.jmh.annotations.Measurement(iterations = 10, time = 3, timeUnit = java.util.concurrent.TimeUnit.SECONDS)
    @org.openjdk.jmh.annotations.Fork(3)
    @org.openjdk.jmh.annotations.BenchmarkMode(org.openjdk.jmh.annotations.Mode.AverageTime)
    @org.openjdk.jmh.annotations.OutputTimeUnit(java.util.concurrent.TimeUnit.NANOSECONDS)
    @org.openjdk.jmh.annotations.DynamicHalt(model = "oscnn")
    @org.openjdk.jmh.annotations.State(org.openjdk.jmh.annotations.Scope.Thread)
    public static class _Benchmark extends se.chalmers.ju2jmh.api.JU2JmhBenchmark {

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testSalute() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testSalute, this.description("testSalute"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testSaluteWithUserNotLogged() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testSaluteWithUserNotLogged, this.description("testSaluteWithUserNotLogged"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testSaluteWithUserWithoutHens() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testSaluteWithUserWithoutHens, this.description("testSaluteWithUserWithoutHens"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testSaluteWithUserWithoutPollaio() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testSaluteWithUserWithoutPollaio, this.description("testSaluteWithUserWithoutPollaio"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testRichiediConsiglioHealthyWeight() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testRichiediConsiglioHealthyWeight, this.description("testRichiediConsiglioHealthyWeight"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testRichiediConsiglioUnhealthyWeight() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testRichiediConsiglioUnhealthyWeight, this.description("testRichiediConsiglioUnhealthyWeight"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testRichiediConsiglioOverweight() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testRichiediConsiglioOverweight, this.description("testRichiediConsiglioOverweight"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testRichiediConsiglioNullHen() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testRichiediConsiglioNullHen, this.description("testRichiediConsiglioNullHen"));
        }

        @java.lang.Override
        public void before() throws java.lang.Throwable {
            super.before();
            this.implementation().setUp();
        }

        private SaluteControllerTestBenchmark implementation;

        @java.lang.Override
        public void createImplementation() throws java.lang.Throwable {
            this.implementation = new SaluteControllerTestBenchmark();
        }

        @java.lang.Override
        public SaluteControllerTestBenchmark implementation() {
            return this.implementation;
        }
    }
}
