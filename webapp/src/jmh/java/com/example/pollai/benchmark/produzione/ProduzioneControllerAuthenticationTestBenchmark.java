package com.example.pollai.benchmark.produzione;

import com.example.pollai.produzione.*;

import com.example.pollai.utente.UtenteService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProduzioneControllerAuthenticationTestBenchmark {

    @Mock
    private ProduzioneService produzioneService;

    @Mock
    private UtenteService utenteService;

    @Mock
    private RestTemplate restTemplate;

    @Mock
    private HttpSession session;

    @Mock
    private HttpServletRequest request;

    @Mock
    private RedirectAttributes redirectAttributes;

    @InjectMocks
    private ProduzioneController controller;

    @Test
    public void productionPagesRequireALoggedInUser() throws Exception {
        when(session.getAttribute("user")).thenReturn(null);
        assertEquals("login", controller.produzione(session));
        assertEquals("login", controller.inserisciUova("2025-01-01", 3, request, session));
        assertEquals("login", controller.archivioProduzione("1 month", session, request, redirectAttributes));
        assertEquals("login", controller.predizioneProduzione("1 month", "mangime", 20, session, request, redirectAttributes));
        verifyNoInteractions(produzioneService, utenteService, restTemplate, redirectAttributes);
    }

    @org.openjdk.jmh.annotations.Measurement(iterations = 10, time = 3, timeUnit = java.util.concurrent.TimeUnit.SECONDS)
    @org.openjdk.jmh.annotations.Fork(3)
    @org.openjdk.jmh.annotations.BenchmarkMode(org.openjdk.jmh.annotations.Mode.AverageTime)
    @org.openjdk.jmh.annotations.OutputTimeUnit(java.util.concurrent.TimeUnit.NANOSECONDS)
    @org.openjdk.jmh.annotations.DynamicHalt(model = "oscnn")
    @org.openjdk.jmh.annotations.State(org.openjdk.jmh.annotations.Scope.Thread)
    public static class _Benchmark extends se.chalmers.ju2jmh.api.JU2JmhBenchmark {

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_productionPagesRequireALoggedInUser() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::productionPagesRequireALoggedInUser, this.description("productionPagesRequireALoggedInUser"));
        }

        private ProduzioneControllerAuthenticationTestBenchmark implementation;

        @java.lang.Override
        public void createImplementation() throws java.lang.Throwable {
            this.implementation = new ProduzioneControllerAuthenticationTestBenchmark();
            org.mockito.MockitoAnnotations.openMocks(this.implementation);
        }

        @java.lang.Override
        public ProduzioneControllerAuthenticationTestBenchmark implementation() {
            return this.implementation;
        }
    }
}
