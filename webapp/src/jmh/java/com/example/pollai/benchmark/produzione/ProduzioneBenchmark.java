package com.example.pollai.benchmark.produzione;

import com.example.pollai.pollaio.Pollaio;
import com.example.pollai.produzione.DatiProduzione;
import com.example.pollai.produzione.ProduzioneDAO;
import com.example.pollai.produzione.ProduzioneService;
import org.openjdk.jmh.annotations.*;
import org.springframework.test.util.ReflectionTestUtils;

import java.lang.reflect.Proxy;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Measurement(iterations = 10, time = 3, timeUnit = TimeUnit.SECONDS)
@Fork(3)
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@DynamicHalt(model = "oscnn")
@State(Scope.Thread)
public class ProduzioneBenchmark {

    private ProduzioneService produzioneService;
    private ProduzioneDAO produzioneDAO;

    private Pollaio pollaio;
    private DatiProduzione produzione;
    private LocalDate dataBenchmark;

    @Param({"10", "100", "1000", "10000"})
    private int numeroElementi;

    @Setup(Level.Trial)
    public void setupTrial() {
        List<Integer> uova = new ArrayList<>();
        for (int i = 0; i < numeroElementi; i++) {
            uova.add(10);
        }
        int totale = numeroElementi * 10;

        produzioneDAO = (ProduzioneDAO) Proxy.newProxyInstance(
                ProduzioneDAO.class.getClassLoader(),
                new Class<?>[]{ProduzioneDAO.class},
                (proxy, method, args) -> {
                    switch (method.getName()) {
                        case "save":
                            return args[0];
                        case "findUovaAfterDate":
                            return uova;
                        case "sumUovaAfterDate":
                            return totale;
                        case "hashCode":
                            return System.identityHashCode(proxy);
                        case "equals":
                            return proxy == args[0];
                        case "toString":
                            return "ProduzioneDAO-stub";
                        default:
                            return null;
                    }
                });

        produzioneService = new ProduzioneService();
        ReflectionTestUtils.setField(produzioneService, "produzioneDAO", produzioneDAO);
        dataBenchmark = LocalDate.of(2026, 1, 1);
    }

    @Setup(Level.Invocation)
    public void setupInvocation() {
        pollaio = new Pollaio();
        produzione = new DatiProduzione();
    }

    @Benchmark
    public DatiProduzione benchmarkCreateProduzione() {
        return produzioneService.createProduzione(pollaio);
    }

    @Benchmark
    public DatiProduzione benchmarkAggiornaUovaGiorno() {
        return produzioneService.aggiornaUovaGiorno(10, produzione, dataBenchmark);
    }

    @Benchmark
    public int benchmarkGetProduzionePeriodo() {
        return produzioneService.getProduzionePeriodo(dataBenchmark, produzione);
    }
}