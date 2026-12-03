package com.example.pollai.rac;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import com.example.pollai.magazzino.Cibo;
import com.example.pollai.magazzino.Farmaco;
import com.example.pollai.magazzino.Magazzino;
import com.example.pollai.pollaio.Gallina;
import com.example.pollai.pollaio.Pollaio;
import com.example.pollai.produzione.DatiProduzione;
import com.example.pollai.utente.Utente;

import java.time.LocalDate;

/**
 * Driver per il Runtime Assertion Checking (OpenJML --rac).
 *
 * Due tipi di scenari:
 *  - POSITIVI: rispettano le precondizioni, quindi NON devono sollevare violazioni JML.
 *  - NEGATIVI: violano di proposito una precondizione/invariante, quindi DEVONO
 *    sollevare una violazione JML (prova che il RAC sta davvero controllando).
 *
 * Exit code 0 solo se tutti gli scenari si comportano come previsto.
 */
public class RacDriver {

    private static int failures = 0;

    interface Scenario {
        void run() throws Exception;
    }

    public static void main(String[] args) {
        // ---------- POSITIVI ----------
        positivo("Cibo: costruttore e setQuantita validi", () -> {
            Cibo c = new Cibo("mais", 100, null);
            c.setQuantita(50);
            check(c.getQuantita() == 50, "quantita attesa 50");
        });

        positivo("Farmaco: costruttore e setQuantita validi", () -> {
            Farmaco f = new Farmaco("antibiotico", 10, null);
            f.setQuantita(0);
            check(f.getQuantita() == 0, "quantita attesa 0");
        });

        positivo("Magazzino: add/remove cibo e farmaco", () -> {
            Magazzino m = new Magazzino();
            Cibo c = new Cibo("mais", 100, null);
            Farmaco f = new Farmaco("vitamine", 5, null);
            m.addCibo(c);
            m.addFarmaco(f);
            check(c.getMagazzino() == m, "cibo deve appartenere al magazzino");
            check(f.getMagazzino() == m, "farmaco deve appartenere al magazzino");
            m.removeCibo(c);
            m.removeFarmaco(f);
            check(c.getMagazzino() == null, "cibo senza magazzino dopo remove");
            check(f.getMagazzino() == null, "farmaco senza magazzino dopo remove");
        });

        positivo("Gallina: costruttore e setter validi", () -> {
            Gallina g = new Gallina("Livornese", 12, 2000, null);
            g.setEta(13);
            g.setPeso(2100);
            g.setRazza("Ancona");
            check(g.getEta() == 13 && g.getPeso() == 2100, "eta/peso attesi");
        });

        positivo("Pollaio: add/remove gallina e quantity coerente", () -> {
            Pollaio p = new Pollaio(0, null, null);
            Gallina g = new Gallina("Livornese", 12, 2000, null);
            p.addGallina(g);
            check(g.getPollaio() == p, "gallina deve appartenere al pollaio");
            check(p.getQuantity() == 1, "quantity attesa 1");
            g.setId(7L);
            check(p.getGallinaByid(7L).isPresent(), "gallina 7 trovata");
            check(!p.getGallinaByid(99L).isPresent(), "gallina 99 assente");
            p.removeGallina(g);
            check(p.getQuantity() == 0, "quantity attesa 0");
            check(g.getPollaio() == null, "gallina senza pollaio dopo remove");
        });

        positivo("DatiProduzione: aggiungiUova e cercaPerGiorno", () -> {
            DatiProduzione d = new DatiProduzione();
            LocalDate oggi = LocalDate.of(2026, 12, 3);
            d.aggiungiUova(oggi, 12);
            check(d.cercaPerGiorno(oggi) == 12, "12 uova attese");
            check(d.cercaPerGiorno(oggi.plusDays(1)) == -1, "-1 per giorno senza dati");
        });

        positivo("Utente: setter validi", () -> {
            Utente u = new Utente();
            u.setNome("Mario");
            u.setCognome("Rossi");
            u.setEmail("mario.rossi@example.com");
            u.setPassword("hash");
            u.setPhone_number("3331234567");
            check("Mario".equals(u.getNome()), "nome atteso");
        });

        // ---------- NEGATIVI (violazione attesa) ----------
        negativo("Cibo: quantita negativa nel costruttore", () ->
                new Cibo("mais", -1, null));

        negativo("Cibo: setQuantita negativa", () ->
                new Cibo("mais", 1, null).setQuantita(-5));

        negativo("Farmaco: setQuantita negativa", () ->
                new Farmaco("vitamine", 1, null).setQuantita(-1));

        negativo("Gallina: eta negativa", () ->
                new Gallina("Livornese", -1, 2000, null));

        negativo("Gallina: razza oltre 20 caratteri", () ->
                new Gallina("RazzaConNomeTroppoLungoPerLInvariante", 1, 100, null));

        negativo("Pollaio: setQuantity negativa", () ->
                new Pollaio().setQuantity(-1));

        negativo("DatiProduzione: uova negative", () ->
                new DatiProduzione().aggiungiUova(LocalDate.now(), -3));

        negativo("Utente: nome oltre 20 caratteri", () ->
                new Utente().setNome("NomeLunghissimoCheSuperaVentiCaratteri"));

        // ---------- ESITO ----------
        System.out.println();
        if (failures == 0) {
            System.out.println("RAC: tutti gli scenari si sono comportati come previsto.");
        } else {
            System.out.println("RAC: " + failures + " scenario/i inattesi.");
            System.exit(1);
        }
    }

    // ------------------------------------------------------------------ helper

    private static String esegui(Scenario s, Throwable[] errore) {
        PrintStream oldOut = System.out, oldErr = System.err;
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        PrintStream cap = new PrintStream(bos, true);
        System.setOut(cap);
        System.setErr(cap);
        try {
            s.run();
        } catch (Throwable t) {
            errore[0] = t;
        } finally {
            System.setOut(oldOut);
            System.setErr(oldErr);
        }
        return bos.toString();
    }

    private static boolean haViolazioneNelLog(String out) {
        return out.contains("verify: JML");
    }

    private static void positivo(String nome, Scenario s) {
        Throwable[] err = new Throwable[1];
        String out = esegui(s, err);
        if (err[0] == null && !haViolazioneNelLog(out)) {
            System.out.println("[OK]   " + nome);
        } else {
            failures++;
            System.out.println("[FAIL] " + nome + "  ->  violazione/eccezione inattesa: "
                    + (err[0] != null ? descrivi(err[0]) : out.trim()));
        }
    }

    private static void negativo(String nome, Scenario s) {
        Throwable[] err = new Throwable[1];
        String out = esegui(s, err);
        if (haViolazioneNelLog(out) || (err[0] != null && isViolazioneJml(err[0]))) {
            System.out.println("[OK]   " + nome + "  ->  violazione JML rilevata come previsto");
        } else if (err[0] != null) {
            failures++;
            System.out.println("[FAIL] " + nome + "  ->  eccezione non JML: " + descrivi(err[0]));
        } else {
            failures++;
            System.out.println("[FAIL] " + nome + "  ->  nessuna violazione JML rilevata (atteso errore)");
        }
    }

    private static boolean isViolazioneJml(Throwable t) {
        String n = t.getClass().getName();
        return n.contains("Jml") || n.contains("jmlspecs");
    }

    private static String descrivi(Throwable t) {
        return t.getClass().getName() + ": " + t.getMessage();
    }

    private static void check(boolean cond, String msg) {
        if (!cond) {
            throw new IllegalStateException("check fallito: " + msg);
        }
    }
}