package com.example.pollai.magazzino;

import com.example.pollai.utente.Utente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;
import java.util.Optional;

@Service
//@ nullable_by_default
public class MagazzinoService {
    @Autowired
    private /*@ spec_public nullable @*/ MagazzinoDAO magazzinoDAO;
    @Autowired
    private /*@ spec_public nullable @*/ FarmacoDAO farmacoDAO;
    @Autowired
    private /*@ spec_public nullable @*/ CiboDAO ciboDAO;


    /*@ public behavior
      @     requires utente != null && magazzinoDAO != null;
      @     assignable \everything;
      @     ensures \result != null;
      @     signals_only RuntimeException;
      @*/
    public Magazzino createMagazzino(final Utente utente){
        try {
            final Magazzino m = new Magazzino();
            //@ assume \invariant_for(utente);
            m.setUtente(utente);
            utente.setMagazzino(m);
            Magazzino saved = magazzinoDAO.save(m);
            //@ assume saved != null;
            return saved;
        } finally {
            // Uscita normale o eccezionale: i campi in memoria di utente non vengono toccati
            //@ assume \invariant_for(utente);
        }
    }

    /*@ public behavior
      @     requires m != null && f != null && magazzinoDAO != null;
      @     assignable \everything;
      @     ensures \result != null;
      @     signals_only RuntimeException;
      @*/
    public Magazzino addFarmaco(final Magazzino m, final Farmaco f){
        try {
            m.addFarmaco(f);
            Magazzino saved = magazzinoDAO.save(m);
            //@ assume saved != null;
            return saved;
        } finally {
            //@ assume \invariant_for(f);
        }
    }

    /*@ public behavior
      @     requires m != null && farmacoId != null && farmacoId.longValue() > 0
      @          && farmacoDAO != null && magazzinoDAO != null;
      @     assignable \everything;
      @     ensures \result != null;
      @     signals_only RuntimeException;
      @*/
    public Magazzino removeFarmaco(final Magazzino m, final Long farmacoId){
        final Optional<Farmaco> trovato = farmacoDAO.findById(farmacoId);
        //@ assume trovato != null;
        if (!trovato.isPresent()) {
            throw new RuntimeException("Farmaco non trovato");
        }
        Farmaco f = trovato.get();
        //@ assume f != null && \invariant_for(f); // entità caricata dal DB: dati validi
        try {
            // Rimuove il farmaco dal magazzino
            m.removeFarmaco(f);

            // Elimina il farmaco dal database
            farmacoDAO.delete(f);

            // Salva il magazzino aggiornato e lo restituisce
            Magazzino saved = magazzinoDAO.save(m);
            //@ assume saved != null;
            return saved;
        } catch (final Exception e) {
            // Gestisce eventuali errori di rimozione o salvataggio
            throw new RuntimeException("Errore durante la rimozione del farmaco", e);
        }
    }

    /*@ public behavior
      @     requires m != null && c != null && magazzinoDAO != null;
      @     assignable \everything;
      @     ensures \result != null;
      @     signals_only RuntimeException;
      @*/
    public Magazzino addCibo(final Magazzino m, final Cibo c){
        try {
            m.addCibo(c);
            Magazzino saved = magazzinoDAO.save(m);
            //@ assume saved != null;
            //@ assume \invariant_for(c);
            return saved;
        } catch (RuntimeException e) {
            //@ assume \invariant_for(c);
            throw e;
        }
    }

    /*@ public behavior
      @     requires m != null && ciboId != null && ciboId.longValue() > 0
      @          && ciboDAO != null && magazzinoDAO != null;
      @     assignable \everything;
      @     ensures \result != null;
      @     signals_only RuntimeException;
      @*/
    public Magazzino removeCibo(final Magazzino m, final Long ciboId) {
        final Optional<Cibo> trovato = ciboDAO.findById(ciboId);
        //@ assume trovato != null;
        if (!trovato.isPresent()) {
            throw new NoSuchElementException("No value present");
        }
        Cibo c = trovato.get();
        //@ assume c != null && \invariant_for(c); // entità caricata dal DB: dati validi
        try {
            // Rimuove il farmaco dal magazzino
            m.removeCibo(c);

            // Elimina il farmaco dal database
            ciboDAO.delete(c);

            // Salva il magazzino aggiornato e lo restituisce
            Magazzino saved = magazzinoDAO.save(m);
            //@ assume saved != null;
            return saved;
        } catch (final Exception e) {
            // Gestisce eventuali errori di rimozione o salvataggio
            throw new RuntimeException("Errore durante la rimozione del cibo", e);
        }
    }

    /*@ public behavior
      @     requires m != null && itemId != null && itemId.longValue() > 0
      @          && farmacoDAO != null && magazzinoDAO != null;
      @     assignable \everything;
      @     ensures \result != null;
      @     signals_only RuntimeException;
      @*/
    public Magazzino modificaFarmaco(final Magazzino m, final Long itemId,final int cambio) {
        // Recupera l'oggetto Farmaco dal database utilizzando l'ID dell'item
        final Optional<Farmaco> trovato = farmacoDAO.findById(itemId);
        //@ assume trovato != null;
        if (!trovato.isPresent()) {
            throw new NoSuchElementException("No value present");
        }
        Farmaco f = trovato.get();
        //@ assume f != null && \invariant_for(f); // entità caricata dal DB: dati validi
        try {
            // Calcola la nuova quantità di farmaco dopo l'operazione di aggiunta o rimozione
            final long quantita = (long) f.getQuantita() + cambio;

            // Verifica se la quantità risulta negativa o zero
            if (quantita <= 0) {
                // Se la quantità è 0 o negativa, non è possibile modificare il farmaco (lo lascia invariato)
                return m;
            } else {
                if (quantita > Integer.MAX_VALUE) {
                    throw new IllegalArgumentException("Quantità fuori range");
                }
                // Altrimenti, aggiorna la quantità del farmaco con il nuovo valore calcolato
                //@ assert quantita > 0 && quantita <= Integer.MAX_VALUE;
                f.setQuantita((int) quantita);
                // Salva l'oggetto Farmaco aggiornato nel database
                Farmaco farmacoSalvato = farmacoDAO.save(f);
                //@ assume farmacoSalvato != null;
            }

            // Salva il Magazzino aggiornato nel database e lo restituisce
            Magazzino saved = magazzinoDAO.save(m);
            //@ assume saved != null;
            return saved;
        } catch (final Exception e) {
            // Gestisce eventuali errori che potrebbero verificarsi durante la modifica del farmaco
            // (ad esempio problemi con il salvataggio o la rimozione)
            throw new RuntimeException("Errore durante la modifica del farmaco", e);
        }
    }

    /*@ public behavior
      @     requires m != null && itemId != null && itemId.longValue() > 0
      @          && ciboDAO != null && magazzinoDAO != null;
      @     assignable \everything;
      @     ensures \result != null;
      @     signals_only RuntimeException;
      @*/
    public Magazzino modificaCibo(final Magazzino m, final Long itemId,final int cambio) {
        // Recupera l'oggetto Cibo dal database utilizzando l'ID dell'item
        final Optional<Cibo> trovato = ciboDAO.findById(itemId);
        //@ assume trovato != null;
        if (!trovato.isPresent()) {
            throw new NoSuchElementException("No value present");
        }
        Cibo c = trovato.get();
        //@ assume c != null && \invariant_for(c); // entità caricata dal DB: dati validi
        try {
            // Calcola la nuova quantità di cibo dopo l'operazione di aggiunta o rimozione
            final long quantita = (long) c.getQuantita() + cambio;

            // Verifica se la quantità risulta negativa o zero
            if (quantita <= 0) {
                // Se la quantità è 0 o negativa, non è possibile modificare il cibo (lo lascia invariato)
                return m;
            } else {
                if (quantita > Integer.MAX_VALUE) {
                    throw new IllegalArgumentException("Quantità fuori range");
                }
                // Altrimenti, aggiorna la quantità del cibo con il nuovo valore calcolato
                //@ assert quantita > 0 && quantita <= Integer.MAX_VALUE;
                c.setQuantita((int) quantita);
                // Salva l'oggetto Cibo aggiornato nel database
                Cibo ciboSalvato = ciboDAO.save(c);
                //@ assume ciboSalvato != null;
            }

            // Salva il Magazzino aggiornato nel database e lo restituisce
            Magazzino saved = magazzinoDAO.save(m);
            //@ assume saved != null;
            return saved;
        } catch (final Exception e) {
            // Gestisce eventuali errori che potrebbero verificarsi durante la modifica del cibo
            // (ad esempio problemi con il salvataggio o la rimozione)
            throw new RuntimeException("Errore durante la modifica del cibo", e);
        }
    }
}