package com.example.pollai.benchmark.produzione;

import com.example.pollai.produzione.*;

import com.example.pollai.pollaio.Pollaio;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProduzioneCoverageTestBenchmark {

    @Mock
    private ProduzioneDAO produzioneDAO;

    @InjectMocks
    private ProduzioneService produzioneService;

    private int numeroElementi = 10;

    @Test
    public void predictionStoresAndReturnsTheValue() {
        Prediction prediction = new Prediction();
        prediction.setPrediction(42);
        assertEquals(42, prediction.getPrediction());
    }

    @Test
    public void productionStoresDailyEggCountsAndReturnsThemInDateOrder() {
        DatiProduzione production = new DatiProduzione();
        LocalDate earlierDate = LocalDate.of(2025, 1, 1);
        LocalDate laterDate = earlierDate.plusDays(1);
        Map<LocalDate, Integer> dailyCounts = new HashMap<>(Map.of(laterDate, 7, earlierDate, 5));
        production.setId(12L);
        production.setPollaio(new Pollaio());
        production.setUovaPerGiorno(dailyCounts);
        assertEquals(12L, production.getId());
        assertNotNull(production.getPollaio());
        assertEquals(List.of(earlierDate, laterDate), production.getUovaPerGiorno().keySet().stream().toList());
        assertEquals(5, production.cercaPerGiorno(earlierDate));
        assertEquals(-1, production.cercaPerGiorno(earlierDate.minusDays(1)));
        production.aggiungiUova(laterDate, 9);
        assertEquals(9, production.cercaPerGiorno(laterDate));
    }

    @Test
    public void createsProductionAndAssociatesItWithTheHenhouse() {
        Pollaio pollaio = new Pollaio();
        when(produzioneDAO.save(any(DatiProduzione.class))).thenAnswer(invocation -> invocation.getArgument(0));
        DatiProduzione result = produzioneService.createProduzione(pollaio);
        assertSame(pollaio, result.getPollaio());
        assertSame(result, pollaio.getProduzione());
        verify(produzioneDAO).save(result);
    }

    @Test
    public void updatesDailyEggCountAndSumsProductionAfterDate() {
        DatiProduzione production = new DatiProduzione();
        production.setId(4L);
        LocalDate date = LocalDate.of(2025, 2, 1);
        // Stessa logica del benchmark manuale: totale = numeroElementi * 10
        int totale = numeroElementi * 10;
        when(produzioneDAO.save(production)).thenReturn(production);
        when(produzioneDAO.sumUovaAfterDate(4L, date)).thenReturn(totale);
        assertSame(production, produzioneService.aggiornaUovaGiorno(6, production, date));
        assertEquals(6, production.cercaPerGiorno(date));
        assertEquals(totale, produzioneService.getProduzionePeriodo(date, production));
        verify(produzioneDAO).sumUovaAfterDate(4L, date);
    }

    @org.openjdk.jmh.annotations.Measurement(iterations = 10, time = 3, timeUnit = java.util.concurrent.TimeUnit.SECONDS)
    @org.openjdk.jmh.annotations.Fork(3)
    @org.openjdk.jmh.annotations.BenchmarkMode(org.openjdk.jmh.annotations.Mode.AverageTime)
    @org.openjdk.jmh.annotations.OutputTimeUnit(java.util.concurrent.TimeUnit.NANOSECONDS)
    @org.openjdk.jmh.annotations.DynamicHalt(model = "oscnn")
    @org.openjdk.jmh.annotations.State(org.openjdk.jmh.annotations.Scope.Thread)
    public static class _Benchmark extends se.chalmers.ju2jmh.api.JU2JmhBenchmark {

        @org.openjdk.jmh.annotations.Param({"10", "100", "1000", "10000"})
        private int numeroElementi;

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_predictionStoresAndReturnsTheValue() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::predictionStoresAndReturnsTheValue, this.description("predictionStoresAndReturnsTheValue"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_productionStoresDailyEggCountsAndReturnsThemInDateOrder() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::productionStoresDailyEggCountsAndReturnsThemInDateOrder, this.description("productionStoresDailyEggCountsAndReturnsThemInDateOrder"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_createsProductionAndAssociatesItWithTheHenhouse() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::createsProductionAndAssociatesItWithTheHenhouse, this.description("createsProductionAndAssociatesItWithTheHenhouse"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_updatesDailyEggCountAndSumsProductionAfterDate() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::updatesDailyEggCountAndSumsProductionAfterDate, this.description("updatesDailyEggCountAndSumsProductionAfterDate"));
        }

        private ProduzioneCoverageTestBenchmark implementation;

        @java.lang.Override
        public void createImplementation() throws java.lang.Throwable {
            this.implementation = new ProduzioneCoverageTestBenchmark();
            this.implementation.numeroElementi = this.numeroElementi;
            org.mockito.MockitoAnnotations.openMocks(this.implementation);
        }

        @java.lang.Override
        public ProduzioneCoverageTestBenchmark implementation() {
            return this.implementation;
        }
    }
}