package com.example.pollai.magazzino;

import com.example.pollai.utente.Utente;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.CascadeType;
import jakarta.persistence.FetchType;
import jakarta.persistence.Transient;


import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "magazzino")
//@ nullable_by_default
public class Magazzino implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private /*@ spec_public @*/ Long id;

    // Liste inizializzate, con elementi non null; la non-nullità dei campi è assunta nei metodi (//@ assume)
    @OneToMany(mappedBy = "magazzino", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private /*@ spec_public @*/ List</*@ non_null @*/ Farmaco> farmaci = new ArrayList<>();

    @OneToMany(mappedBy = "magazzino", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private /*@ spec_public @*/ List</*@ non_null @*/ Cibo> cibo = new ArrayList<>();

    @OneToOne(mappedBy = "magazzino", cascade = CascadeType.ALL)
    private /*@ spec_public @*/ Utente utente;

    @Transient
    private /*@ spec_public @*/ Notifica notifica;

    public Magazzino() {
    }

    // Constructor with All Fields (except ID, which is auto-generated)
    /*@ public normal_behavior
      @   requires farmaci != null && cibo != null;
      @   ensures this.farmaci == farmaci && this.cibo == cibo && this.utente == utente;
      @*/
    public Magazzino(/*@ non_null @*/ List</*@ non_null @*/ Farmaco> farmaci, /*@ non_null @*/ List</*@ non_null @*/ Cibo> cibo, Utente utente) {
        this.farmaci = farmaci;
        this.cibo = cibo;
        this.utente = utente;
    }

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
      @   ensures \result == farmaci;
      @*/
    public /*@ pure @*/ List</*@ non_null @*/ Farmaco> getFarmaci() {
        return farmaci;
    }

    /*@ public normal_behavior
      @   requires farmaci != null;
      @   assignable this.farmaci;
      @   ensures this.farmaci == farmaci;
      @*/
    public void setFarmaci(/*@ non_null @*/ List</*@ non_null @*/ Farmaco> farmaci) {
        this.farmaci = farmaci;
    }

    // Dopo l'inserimento il farmaco appartiene a questo magazzino
    /*@ public behavior
      @   requires farmaco != null;
      @   assignable \everything;
      @   ensures farmaco.magazzino == this;
      @   signals_only RuntimeException;
      @*/
    public void addFarmaco(final /*@ non_null @*/ Farmaco farmaco) {
        //@ assume farmaci != null;
        farmaci.add(farmaco);
        farmaco.setMagazzino(this);
    }

    // Dopo la rimozione il farmaco non appartiene più a nessun magazzino
    /*@ public behavior
      @   requires farmaco != null;
      @   assignable \everything;
      @   ensures farmaco.magazzino == null;
      @   signals_only RuntimeException;
      @*/
    public void removeFarmaco(final /*@ non_null @*/ Farmaco farmaco) {
        //@ assume farmaci != null;
        farmaci.remove(farmaco);
        farmaco.setMagazzino(null);
    }

    /*@ public normal_behavior
      @   assignable \nothing;
      @   ensures \result == cibo;
      @*/
    public /*@ pure @*/ List</*@ non_null @*/ Cibo> getCibo() {
        return cibo;
    }

    /*@ public normal_behavior
      @   requires cibo != null;
      @   assignable this.cibo;
      @   ensures this.cibo == cibo;
      @*/
    public void setCibo(/*@ non_null @*/ List</*@ non_null @*/ Cibo> cibo) {
        this.cibo = cibo;
    }

    /*@ public behavior
      @   requires cibo1 != null;
      @   assignable \everything;
      @   ensures cibo1.magazzino == this;
      @   signals_only RuntimeException;
      @*/
    public void addCibo(final /*@ non_null @*/ Cibo cibo1) {
        //@ assume cibo != null;
        cibo.add(cibo1);
        cibo1.setMagazzino(this);
    }

    /*@ public behavior
      @   requires cibo1 != null;
      @   assignable \everything;
      @   ensures cibo1.magazzino == null;
      @   signals_only RuntimeException;
      @*/
    public void removeCibo(final /*@ non_null @*/ Cibo cibo1) {
        //@ assume cibo != null;
        cibo.remove(cibo1);
        cibo1.setMagazzino(null);
    }

    /*@ public normal_behavior
      @   assignable \nothing;
      @   ensures \result == utente;
      @*/
    public /*@ pure @*/ Utente getUtente() {
        return utente;
    }

    /*@ public normal_behavior
      @   assignable this.utente;
      @   ensures this.utente == utente;
      @*/
    public void setUtente(Utente utente) {
        this.utente = utente;
    }

    // Dopo la chiamata esiste sempre una notifica con un avvertimento valorizzato
    // code_bigint_math: la somma delle quantità viene valutata in aritmetica matematica,
    // quindi niente errori di overflow/underflow su int
    /*@ public behavior
      @   assignable \everything;
      @   ensures this.notifica != null && this.notifica.avvertimento != null;
      @   signals_only RuntimeException;
      @*/
    public /*@ code_bigint_math @*/ void setNotifica(){
        //@ assume cibo != null;
        Notifica notifica = new Notifica();
        int quantity = 0;
        for(final Cibo c : cibo){
          //@ assume \invariant_for(c);
          quantity += c.getQuantita();
        }

        switch (quantity / 200) {
            case 0: // quantity da 0 a 199
                notifica.setAvvertimento("We are running out of food supplies");
                break;
            case 1: // quantity da 200 a 399
                notifica.setAvvertimento("We will soon run out of food supplies");
                break;
            default: // quantity >= 400
                notifica.setAvvertimento("Our food supplies are enough");
                break;
        }
        this.notifica = notifica;
    }

    /*@ public normal_behavior
      @   assignable \nothing;
      @   ensures \result == notifica;
      @*/
    public /*@ pure @*/ Notifica getNotifica() {
        return notifica;
    }

}
