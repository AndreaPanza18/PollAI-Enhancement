package com.example.pollai.benchmark.pollaio;

import com.example.pollai.pollaio.*;

import com.example.pollai.utente.Utente;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

public class PollaioTestBenchmark {

    private Pollaio pollaio;

    @BeforeEach
    public void setUp() {
        pollaio = new Pollaio();
    }

    @Test
    public void testPollaioConstructor_Success() {
        Utente utente = new Utente();
        List<Gallina> galline = new ArrayList<>();
        // Aggiungi una gallina
        galline.add(new Gallina("Razza1", 2, 3, null));
        // Aggiungi un'altra gallina
        galline.add(new Gallina("Razza2", 3, 4, null));
        Pollaio pollaio = new Pollaio(galline.size(), galline, utente);
        assertEquals(2, pollaio.getQuantity(), "La quantità di galline dovrebbe essere 2");
        assertEquals(galline, pollaio.getGalline(), "Le galline dovrebbero essere correttamente assegnate al pollaio");
        assertEquals(utente, pollaio.getUtente(), "L'utente dovrebbe essere correttamente associato al pollaio");
    }

    @Test
    public void testPollaioConstructor_EmptyGalline() {
        Utente utente = new Utente();
        List<Gallina> galline = new ArrayList<>();
        Pollaio pollaio = new Pollaio(0, galline, utente);
        assertEquals(0, pollaio.getQuantity(), "La quantità di galline dovrebbe essere 0");
        assertTrue(pollaio.getGalline().isEmpty(), "La lista di galline dovrebbe essere vuota");
        assertEquals(utente, pollaio.getUtente(), "L'utente dovrebbe essere correttamente associato al pollaio");
    }

    @Test
    public void testAddGallina() {
        Pollaio pollaio = new Pollaio(0, new ArrayList<>(), new Utente());
        Gallina gallina = new Gallina("Razza1", 2, 3, null);
        pollaio.addGallina(gallina);
        System.out.println("Galline nel pollaio: " + pollaio.getGalline());
        System.out.println("Quantità di galline: " + pollaio.getQuantity());
        System.out.println("Pollaio associato alla gallina: " + gallina.getPollaio());
        assertEquals(1, pollaio.getQuantity(), "La quantità di galline dovrebbe essere 1 dopo l'aggiunta");
        assertTrue(pollaio.getGalline().contains(gallina), "La gallina dovrebbe essere aggiunta alla lista di galline");
        assertEquals(pollaio, gallina.getPollaio(), "Il pollaio della gallina dovrebbe essere correttamente associato");
    }

    @Test
    public void testAddNullGallina() {
        Pollaio pollaio = new Pollaio();
        assertThrows(IllegalArgumentException.class, () -> pollaio.addGallina(null), "Dovrebbe lanciare un'eccezione quando si tenta di aggiungere una gallina null");
    }

    @Test
    public void testRemoveGallina() {
        Pollaio pollaio = new Pollaio();
        Gallina gallina = new Gallina();
        pollaio.addGallina(gallina);
        assertEquals(1, pollaio.getGalline().size());
        pollaio.removeGallina(gallina);
        assertEquals(0, pollaio.getGalline().size());
    }

    @Test
    public void testGallinaSetPollaio() {
        Pollaio pollaio1 = new Pollaio();
        Pollaio pollaio2 = new Pollaio();
        Gallina gallina = new Gallina("Razza1", 2, 3, pollaio1);
        assertEquals(pollaio1, gallina.getPollaio(), "La gallina dovrebbe essere associata al primo pollaio");
        gallina.setPollaio(pollaio2);
        assertEquals(pollaio2, gallina.getPollaio(), "La gallina dovrebbe essere ora associata al secondo pollaio");
    }

    @Test
    public void testSetGalline_Success() {
        Pollaio pollaio = new Pollaio();
        List<Gallina> galline = new ArrayList<>();
        galline.add(new Gallina("Razza1", 2, 3, pollaio));
        galline.add(new Gallina("Razza2", 3, 4, pollaio));
        pollaio.setGalline(galline);
        assertEquals(galline, pollaio.getGalline(), "Il getter dovrebbe restituire la lista di galline impostata.");
        assertEquals(2, pollaio.getGalline().size(), "La lista di galline dovrebbe contenere 2 elementi.");
    }

    @Test
    public void testSetGalline_EmptyList() {
        Pollaio pollaio = new Pollaio();
        List<Gallina> gallineVuote = new ArrayList<>();
        pollaio.setGalline(gallineVuote);
        assertEquals(0, pollaio.getGalline().size(), "La lista di galline dovrebbe essere vuota.");
    }

    @Test
    public void testSetGetId() {
        Pollaio pollaio = new Pollaio();
        Long expectedId = 123L;
        pollaio.setId(expectedId);
        assertEquals(expectedId, pollaio.getId(), "L'ID restituito dal getter non corrisponde a quello impostato.");
    }

    @Test
    public void testGetGallinaById_Found() {
        Pollaio pollaio = new Pollaio();
        Gallina gallina1 = new Gallina("Razza1", 2, 2000, pollaio);
        Gallina gallina2 = new Gallina("Razza2", 3, 2000, pollaio);
        gallina1.setId(1L);
        gallina2.setId(2L);
        pollaio.setGalline(List.of(gallina1, gallina2));
        Long gallina1Id = gallina1.getId();
        Optional<Gallina> result = pollaio.getGallinaByid(gallina1Id.intValue());
        assertTrue(result.isPresent(), "La gallina con ID " + gallina1Id + " dovrebbe essere trovata.");
        assertEquals(gallina1, result.get(), "La gallina trovata non è quella attesa.");
    }

    @Test
    public void testGetGallinaById_NotFound() {
        Gallina gallina1 = new Gallina("Razza1", 2, 2000, pollaio);
        Gallina gallina2 = new Gallina("Razza2", 3, 2000, pollaio);
        gallina1.setId(1L);
        gallina2.setId(2L);
        pollaio.setGalline(List.of(gallina1, gallina2));
        Optional<Gallina> result = pollaio.getGallinaByid(999);
        assertFalse(result.isPresent(), "Non dovrebbe esserci una gallina con ID 999.");
    }

    @org.openjdk.jmh.annotations.Measurement(iterations = 10, time = 3, timeUnit = java.util.concurrent.TimeUnit.SECONDS)
    @org.openjdk.jmh.annotations.Fork(3)
    @org.openjdk.jmh.annotations.BenchmarkMode(org.openjdk.jmh.annotations.Mode.AverageTime)
    @org.openjdk.jmh.annotations.OutputTimeUnit(java.util.concurrent.TimeUnit.NANOSECONDS)
    @org.openjdk.jmh.annotations.DynamicHalt(model = "oscnn")
    @org.openjdk.jmh.annotations.State(org.openjdk.jmh.annotations.Scope.Thread)
    public static class _Benchmark extends se.chalmers.ju2jmh.api.JU2JmhBenchmark {

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testPollaioConstructor_Success() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testPollaioConstructor_Success, this.description("testPollaioConstructor_Success"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testPollaioConstructor_EmptyGalline() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testPollaioConstructor_EmptyGalline, this.description("testPollaioConstructor_EmptyGalline"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testAddGallina() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testAddGallina, this.description("testAddGallina"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testAddNullGallina() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testAddNullGallina, this.description("testAddNullGallina"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testRemoveGallina() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testRemoveGallina, this.description("testRemoveGallina"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testGallinaSetPollaio() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testGallinaSetPollaio, this.description("testGallinaSetPollaio"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testSetGalline_Success() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testSetGalline_Success, this.description("testSetGalline_Success"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testSetGalline_EmptyList() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testSetGalline_EmptyList, this.description("testSetGalline_EmptyList"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testSetGetId() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testSetGetId, this.description("testSetGetId"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testGetGallinaById_Found() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testGetGallinaById_Found, this.description("testGetGallinaById_Found"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testGetGallinaById_NotFound() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testGetGallinaById_NotFound, this.description("testGetGallinaById_NotFound"));
        }

        @java.lang.Override
        public void before() throws java.lang.Throwable {
            super.before();
            this.implementation().setUp();
        }

        private PollaioTestBenchmark implementation;

        @java.lang.Override
        public void createImplementation() throws java.lang.Throwable {
            this.implementation = new PollaioTestBenchmark();
        }

        @java.lang.Override
        public PollaioTestBenchmark implementation() {
            return this.implementation;
        }
    }
}
