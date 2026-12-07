package com.example.pollai.benchmark.magazzino;

import com.example.pollai.magazzino.*;

import com.example.pollai.utente.Utente;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class MagazzinoServiceTestBenchmark {

    @InjectMocks
    private MagazzinoService magazzinoService;

    @Mock
    private MagazzinoDAO magazzinoDAO;

    @Mock
    private FarmacoDAO farmacoDAO;

    @Mock
    private CiboDAO ciboDAO;

    private Magazzino magazzino;

    private Utente utente;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        magazzino = new Magazzino();
        utente = new Utente();
        utente.setMagazzino(magazzino);
        magazzino.setUtente(utente);
    }

    @Test
    public void testCreateMagazzino() {
        when(magazzinoDAO.save(any(Magazzino.class))).thenReturn(magazzino);
        Magazzino result = magazzinoService.createMagazzino(utente);
        assertNotNull(result);
        assertEquals(utente, result.getUtente());
        verify(magazzinoDAO, times(1)).save(any(Magazzino.class));
    }

    @Test
    public void testAddFarmaco() {
        Farmaco farmaco = new Farmaco();
        when(magazzinoDAO.save(any(Magazzino.class))).thenReturn(magazzino);
        Magazzino result = magazzinoService.addFarmaco(magazzino, farmaco);
        assertTrue(result.getFarmaci().contains(farmaco));
        verify(magazzinoDAO, times(1)).save(magazzino);
    }

    @Test
    public void testRemoveFarmaco() {
        Magazzino magazzino = new Magazzino();
        Farmaco farmaco = new Farmaco("Antibiotico", 10, magazzino);
        farmaco.setId(1L);
        magazzino.addFarmaco(farmaco);
        when(farmacoDAO.findById(1L)).thenReturn(Optional.of(farmaco));
        when(magazzinoDAO.save(any(Magazzino.class))).thenAnswer(invocation -> invocation.getArgument(0));
        Magazzino result = magazzinoService.removeFarmaco(magazzino, 1L);
        assertNotNull(result);
        assertEquals(0, result.getFarmaci().size());
        verify(farmacoDAO).delete(farmaco);
    }

    @Test
    public void testRemoveFarmacoException() {
        Magazzino magazzino = new Magazzino();
        Farmaco farmaco = new Farmaco("Antibiotico", 10, magazzino);
        farmaco.setId(1L);
        magazzino.addFarmaco(farmaco);
        when(farmacoDAO.findById(1L)).thenReturn(Optional.of(farmaco));
        doThrow(new RuntimeException("Errore simulato")).when(farmacoDAO).delete(farmaco);
        RuntimeException exception = assertThrows(RuntimeException.class, () -> magazzinoService.removeFarmaco(magazzino, 1L));
        assertTrue(exception.getMessage().contains("Errore durante la rimozione del farmaco"));
        verify(farmacoDAO).delete(farmaco);
        verify(magazzinoDAO, never()).save(any(Magazzino.class));
    }

    @Test
    public void testModificaFarmaco() {
        Farmaco farmaco = new Farmaco();
        farmaco.setId(1L);
        farmaco.setQuantita(10);
        when(farmacoDAO.findById(1L)).thenReturn(java.util.Optional.of(farmaco));
        when(magazzinoDAO.save(magazzino)).thenReturn(magazzino);
        Magazzino result = magazzinoService.modificaFarmaco(magazzino, 1L, 5);
        assertEquals(15, farmaco.getQuantita());
        verify(farmacoDAO, times(1)).save(farmaco);
        verify(magazzinoDAO, times(1)).save(magazzino);
    }

    @Test
    public void testModificaFarmacoWithNegativeQuantity() {
        Farmaco farmaco = new Farmaco();
        farmaco.setId(1L);
        farmaco.setQuantita(10);
        when(farmacoDAO.findById(1L)).thenReturn(java.util.Optional.of(farmaco));
        Magazzino result = magazzinoService.modificaFarmaco(magazzino, 1L, -15);
        // No change
        assertEquals(10, farmaco.getQuantita());
        verify(farmacoDAO, never()).save(farmaco);
        verify(magazzinoDAO, never()).save(magazzino);
    }

    @Test
    public void testModificaFarmacoException() {
        Farmaco farmaco = new Farmaco();
        farmaco.setId(1L);
        farmaco.setQuantita(10);
        when(farmacoDAO.findById(1L)).thenReturn(java.util.Optional.of(farmaco));
        doThrow(new RuntimeException("Errore simulato")).when(farmacoDAO).save(farmaco);
        RuntimeException exception = assertThrows(RuntimeException.class, () -> magazzinoService.modificaFarmaco(magazzino, 1L, 5));
        assertTrue(exception.getMessage().contains("Errore durante la modifica del farmaco"));
        verify(farmacoDAO, times(1)).save(farmaco);
        verify(magazzinoDAO, never()).save(magazzino);
    }

    @Test
    public void testAddCibo() {
        Cibo cibo = new Cibo();
        when(magazzinoDAO.save(any(Magazzino.class))).thenReturn(magazzino);
        Magazzino result = magazzinoService.addCibo(magazzino, cibo);
        assertTrue(result.getCibo().contains(cibo));
        verify(magazzinoDAO, times(1)).save(magazzino);
    }

    @Test
    public void testRemoveCibo() {
        Magazzino magazzino = new Magazzino();
        Cibo cibo = new Cibo("Grano", 10, magazzino);
        cibo.setId(1L);
        magazzino.addCibo(cibo);
        when(ciboDAO.findById(1L)).thenReturn(Optional.of(cibo));
        when(magazzinoDAO.save(any(Magazzino.class))).thenAnswer(invocation -> invocation.getArgument(0));
        Magazzino result = magazzinoService.removeCibo(magazzino, 1L);
        assertNotNull(result);
        assertEquals(0, result.getCibo().size());
        verify(ciboDAO).delete(cibo);
    }

    @Test
    public void testRemoveCiboException() {
        Magazzino magazzino = new Magazzino();
        Cibo cibo = new Cibo("Grano", 10, magazzino);
        cibo.setId(1L);
        magazzino.addCibo(cibo);
        when(ciboDAO.findById(1L)).thenReturn(Optional.of(cibo));
        doThrow(new RuntimeException("Errore simulato")).when(ciboDAO).delete(cibo);
        RuntimeException exception = assertThrows(RuntimeException.class, () -> magazzinoService.removeCibo(magazzino, 1L));
        assertTrue(exception.getMessage().contains("Errore durante la rimozione del cibo"));
        verify(ciboDAO).delete(cibo);
        verify(magazzinoDAO, never()).save(any(Magazzino.class));
    }

    @Test
    public void testModificaCibo() {
        Cibo cibo = new Cibo();
        cibo.setId(1L);
        cibo.setQuantita(10);
        when(ciboDAO.findById(1L)).thenReturn(java.util.Optional.of(cibo));
        when(magazzinoDAO.save(magazzino)).thenReturn(magazzino);
        Magazzino result = magazzinoService.modificaCibo(magazzino, 1L, 5);
        assertEquals(15, cibo.getQuantita());
        verify(ciboDAO, times(1)).save(cibo);
        verify(magazzinoDAO, times(1)).save(magazzino);
    }

    @Test
    public void testModificaCiboWithNegativeQuantity() {
        Cibo cibo = new Cibo();
        cibo.setId(1L);
        cibo.setQuantita(10);
        when(ciboDAO.findById(1L)).thenReturn(java.util.Optional.of(cibo));
        Magazzino result = magazzinoService.modificaCibo(magazzino, 1L, -15);
        // No change
        assertEquals(10, cibo.getQuantita());
        verify(ciboDAO, never()).save(cibo);
        verify(magazzinoDAO, never()).save(magazzino);
    }

    @Test
    public void testModificaCiboException() {
        Cibo cibo = new Cibo();
        cibo.setId(1L);
        cibo.setQuantita(10);
        when(ciboDAO.findById(1L)).thenReturn(java.util.Optional.of(cibo));
        doThrow(new RuntimeException("Errore simulato")).when(ciboDAO).save(cibo);
        RuntimeException exception = assertThrows(RuntimeException.class, () -> magazzinoService.modificaCibo(magazzino, 1L, 5));
        assertTrue(exception.getMessage().contains("Errore durante la modifica del cibo"));
        verify(ciboDAO, times(1)).save(cibo);
        verify(magazzinoDAO, never()).save(magazzino);
    }

    @org.openjdk.jmh.annotations.Measurement(iterations = 10, time = 3, timeUnit = java.util.concurrent.TimeUnit.SECONDS)
    @org.openjdk.jmh.annotations.Fork(3)
    @org.openjdk.jmh.annotations.BenchmarkMode(org.openjdk.jmh.annotations.Mode.AverageTime)
    @org.openjdk.jmh.annotations.OutputTimeUnit(java.util.concurrent.TimeUnit.NANOSECONDS)
    @org.openjdk.jmh.annotations.DynamicHalt(model = "oscnn")
    @org.openjdk.jmh.annotations.State(org.openjdk.jmh.annotations.Scope.Thread)
    public static class _Benchmark extends se.chalmers.ju2jmh.api.JU2JmhBenchmark {

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testCreateMagazzino() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testCreateMagazzino, this.description("testCreateMagazzino"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testAddFarmaco() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testAddFarmaco, this.description("testAddFarmaco"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testRemoveFarmaco() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testRemoveFarmaco, this.description("testRemoveFarmaco"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testRemoveFarmacoException() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testRemoveFarmacoException, this.description("testRemoveFarmacoException"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testModificaFarmaco() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testModificaFarmaco, this.description("testModificaFarmaco"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testModificaFarmacoWithNegativeQuantity() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testModificaFarmacoWithNegativeQuantity, this.description("testModificaFarmacoWithNegativeQuantity"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testModificaFarmacoException() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testModificaFarmacoException, this.description("testModificaFarmacoException"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testAddCibo() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testAddCibo, this.description("testAddCibo"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testRemoveCibo() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testRemoveCibo, this.description("testRemoveCibo"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testRemoveCiboException() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testRemoveCiboException, this.description("testRemoveCiboException"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testModificaCibo() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testModificaCibo, this.description("testModificaCibo"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testModificaCiboWithNegativeQuantity() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testModificaCiboWithNegativeQuantity, this.description("testModificaCiboWithNegativeQuantity"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testModificaCiboException() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testModificaCiboException, this.description("testModificaCiboException"));
        }

        @java.lang.Override
        public void before() throws java.lang.Throwable {
            super.before();
            this.implementation().setUp();
        }

        private MagazzinoServiceTestBenchmark implementation;

        @java.lang.Override
        public void createImplementation() throws java.lang.Throwable {
            this.implementation = new MagazzinoServiceTestBenchmark();
        }

        @java.lang.Override
        public MagazzinoServiceTestBenchmark implementation() {
            return this.implementation;
        }
    }
}
