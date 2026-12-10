package com.example.pollai.benchmark.utente;

import com.example.pollai.utente.*;

import com.example.pollai.pollaio.Pollaio;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.ui.Model;
import java.util.Collections;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UtenteControllerTestBenchmark {

    @Mock
    private UtenteService utenteService;

    @Mock
    private HttpSession session;

    @Mock
    private Model model;

    @InjectMocks
    private UtenteController utenteController;

    private Utente testUser;

    @BeforeEach
    public void setup() {
        testUser = new Utente();
        testUser.setEmail("mario.rossi@example.com");
        testUser.setPassword("Sup3rm@n!");
        testUser.setNome("Mario");
        testUser.setPollaio(null);
        Pollaio testPollaio = new Pollaio();
        testPollaio.setQuantity(10);
        testUser.setPollaio(testPollaio);
    }

    @Test
    public void testLoginSuccess() {
        when(utenteService.autenticazione(eq("mario.rossi@example.com"), eq("Sup3rm@n!"))).thenReturn(Optional.of(testUser));
        String result = utenteController.login("mario.rossi@example.com", "Sup3rm@n!", new MockHttpSession(), new MockHttpServletRequest(), null);
        assertEquals("/areautente", result);
        verify(utenteService, times(1)).autenticazione(anyString(), anyString());
    }

    @Test
    public void testLoginInvalidCredentials() {
        when(utenteService.autenticazione(eq("mario.rossi@example.com"), eq("wrongpassword"))).thenReturn(Optional.empty());
        String result = utenteController.login("mario.rossi@example.com", "wrongpassword", new MockHttpSession(), new MockHttpServletRequest(), model);
        assertEquals("redirect:/", result);
        verify(utenteService, times(1)).autenticazione(anyString(), anyString());
    }

    @Test
    public void testRegister() {
        when(utenteService.saveUtente(any(Utente.class), eq("Sup3rm@n!"))).thenReturn(testUser);
        String result = utenteController.register(testUser, "Sup3rm@n!", new MockHttpSession());
        assertEquals("configura-pollaio", result);
        verify(utenteService, times(1)).saveUtente(any(Utente.class), eq("Sup3rm@n!"));
    }

    @Test
    public void testAreaUtenteWithUserSession() {
        MockHttpSession session = new MockHttpSession();
        session.setAttribute("user", testUser);
        String result = utenteController.areaUtente(session, model);
        assertEquals("areautente", result);
    }

    @Test
    public void testAreaUtenteWithoutUserSession() {
        String result = utenteController.areaUtente(session, model);
        assertEquals("login", result);
    }

    @Test
    public void testGetAllUsers() {
        when(utenteService.getAllUtenti()).thenReturn(Collections.singletonList(testUser));
        String result = utenteController.getUsers(model);
        assertEquals("allusers", result);
        verify(utenteService, times(1)).getAllUtenti();
    }

    @Test
    public void testLoginRedirectToConfiguraPollaioWhenNoPollaio() {
        when(utenteService.autenticazione(eq("mario.rossi@example.com"), eq("Sup3rm@n!"))).thenReturn(Optional.of(testUser));
        testUser.setPollaio(null);
        String result = utenteController.login("mario.rossi@example.com", "Sup3rm@n!", new MockHttpSession(), new MockHttpServletRequest(), null);
        assertEquals("configura-pollaio", result);
    }

    @Test
    public void testAreaUtenteRedirectToConfiguraPollaioWhenNoPollaio() {
        MockHttpSession session = new MockHttpSession();
        session.setAttribute("user", testUser);
        testUser.setPollaio(null);
        String result = utenteController.areaUtente(session, model);
        assertEquals("configura-pollaio", result);
    }

    @Test
    public void testProfilo() {
        MockHttpSession session = new MockHttpSession();
        session.setAttribute("user", testUser);
        String result = utenteController.profilo(session);
        assertEquals("profilo", result);
    }

    @Test
    public void testLogout() {
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setSession(session);
        String result = utenteController.logout(request);
        assertEquals("login", result);
        verify(session, times(1)).invalidate();
    }

    @org.openjdk.jmh.annotations.Measurement(iterations = 10, time = 3, timeUnit = java.util.concurrent.TimeUnit.SECONDS)
    @org.openjdk.jmh.annotations.Fork(3)
    @org.openjdk.jmh.annotations.BenchmarkMode(org.openjdk.jmh.annotations.Mode.AverageTime)
    @org.openjdk.jmh.annotations.OutputTimeUnit(java.util.concurrent.TimeUnit.NANOSECONDS)
    @org.openjdk.jmh.annotations.DynamicHalt(model = "oscnn")
    @org.openjdk.jmh.annotations.State(org.openjdk.jmh.annotations.Scope.Thread)
    public static class _Benchmark extends se.chalmers.ju2jmh.api.JU2JmhBenchmark {

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testLoginSuccess() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testLoginSuccess, this.description("testLoginSuccess"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testLoginInvalidCredentials() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testLoginInvalidCredentials, this.description("testLoginInvalidCredentials"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testRegister() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testRegister, this.description("testRegister"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testAreaUtenteWithUserSession() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testAreaUtenteWithUserSession, this.description("testAreaUtenteWithUserSession"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testAreaUtenteWithoutUserSession() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testAreaUtenteWithoutUserSession, this.description("testAreaUtenteWithoutUserSession"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testGetAllUsers() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testGetAllUsers, this.description("testGetAllUsers"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testLoginRedirectToConfiguraPollaioWhenNoPollaio() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testLoginRedirectToConfiguraPollaioWhenNoPollaio, this.description("testLoginRedirectToConfiguraPollaioWhenNoPollaio"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testAreaUtenteRedirectToConfiguraPollaioWhenNoPollaio() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testAreaUtenteRedirectToConfiguraPollaioWhenNoPollaio, this.description("testAreaUtenteRedirectToConfiguraPollaioWhenNoPollaio"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testProfilo() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testProfilo, this.description("testProfilo"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testLogout() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testLogout, this.description("testLogout"));
        }

        @java.lang.Override
        public void before() throws java.lang.Throwable {
            super.before();
            this.implementation().setup();
        }

        private UtenteControllerTestBenchmark implementation;

        @java.lang.Override
        public void createImplementation() throws java.lang.Throwable {
            this.implementation = new UtenteControllerTestBenchmark();
            org.mockito.MockitoAnnotations.openMocks(this.implementation);
        }

        @java.lang.Override
        public UtenteControllerTestBenchmark implementation() {
            return this.implementation;
        }
    }
}
