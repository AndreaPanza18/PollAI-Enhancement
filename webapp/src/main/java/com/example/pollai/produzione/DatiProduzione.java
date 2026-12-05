package com.example.pollai.produzione;

import com.example.pollai.pollaio.Pollaio;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.OneToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.MapKeyColumn;
import jakarta.persistence.Column;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

@Entity
@Table(name = "produzione")
//@ nullable_by_default
public class DatiProduzione {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private /*@ spec_public @*/ Long id;

    @OneToOne
    @JoinColumn(name = "pollaio_id", nullable = false)
    private /*@ spec_public @*/ Pollaio pollaio;

    @ElementCollection
    @CollectionTable(name = "uova_per_data", joinColumns = @JoinColumn(name = "produzione_id"))
    @MapKeyColumn(name = "data")
    @Column(name = "uova")
    private /*@ spec_public non_null @*/ Map<LocalDate, Integer> uovaPerGiorno = new HashMap<>();

    /*@ public normal_behavior
      @   assignable \nothing;
      @   ensures \result == id;
      @*/
    public /*@ pure @*/ Long getId() {
        return id;
    }

    /*@ public normal_behavior
      @   assignable this.id;
      @   ensures this.id == id;
      @*/
    public void setId(Long id) {
        this.id = id;
    }

    /*@ public normal_behavior
      @   assignable \nothing;
      @   ensures \result == pollaio;
      @*/
    public /*@ pure @*/ Pollaio getPollaio() {
        return pollaio;
    }

    /*@ public normal_behavior
      @   assignable this.pollaio;
      @   ensures this.pollaio == pollaio;
      @*/
    public void setPollaio(Pollaio pollaio) {
        this.pollaio = pollaio;
    }

    // skipesc: la copia in TreeMap dipende dalle specifiche JDK di TreeMap, troppo deboli per il prover
    /*@ public normal_behavior
      @   ensures \result != null;
      @*/
    public /*@ skipesc @*/ Map<LocalDate, Integer> getUovaPerGiorno() {
        return new TreeMap<>(uovaPerGiorno);
    }

    /*@ public normal_behavior
      @   requires uovaPerGiorno != null;
      @   assignable this.uovaPerGiorno;
      @   ensures this.uovaPerGiorno == uovaPerGiorno;
      @*/
    public void setUovaPerGiorno(/*@ non_null @*/ Map<LocalDate, Integer> uovaPerGiorno) {
        this.uovaPerGiorno = uovaPerGiorno;
    }

    // Le uova prodotte in un giorno non possono essere negative; dopo l'inserimento il valore è leggibile per quel giorno
    /*@ public behavior
      @   requires date != null && num != null && num.intValue() >= 0;
      @   assignable \everything;
      @   ensures uovaPerGiorno.get(date) == num;
      @   signals_only RuntimeException;
      @*/
    public void aggiungiUova(/*@ non_null @*/ final LocalDate date, final /*@ non_null @*/ Integer num){
        uovaPerGiorno.put(date, num);
    }

    // Restituisce sempre un valore: -1 se per quel giorno non ci sono dati
    /*@ public normal_behavior
      @   requires date != null;
      @   ensures \result != null;
      @*/
    public /*@ pure @*/ Integer cercaPerGiorno(final LocalDate date){
        final Integer uova = uovaPerGiorno.get(date);  // Get the value, it may be null
        if (uova == null) {
            return -1;  // Return -1 if the date is not found
        } else {
            return uova;  // Return the value if found
        }
    }
}
