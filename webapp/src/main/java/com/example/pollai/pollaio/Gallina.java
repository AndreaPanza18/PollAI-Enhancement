package com.example.pollai.pollaio;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.persistence.Column;


import java.io.Serial;
import java.io.Serializable;

@Entity
@Table(name = "gallina")
//@ nullable_by_default
public class Gallina implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonIgnore
    private /*@ spec_public @*/ Long id;

    @Column(nullable = false, length = 20)
    private /*@ spec_public @*/ String razza;

    @Column(nullable = false)
    private /*@ spec_public @*/ int eta;

    @Column(nullable = false)
    private /*@ spec_public @*/ int peso;

    @ManyToOne
    @JoinColumn(name = "pollaio_id", nullable = false)
    @JsonIgnore
    private /*@ spec_public @*/ Pollaio pollaio;

    @Transient
    private /*@ spec_public @*/ float temperatura;

    @Transient
    private /*@ spec_public @*/ String mangime;

    // Vincoli di dominio e di schema (razza: colonna di al più 20 caratteri)
    //@ public invariant eta >= 0 && peso >= 0;
    //@ public invariant razza == null || razza.length() <= 20;

    public Gallina() {
    }

    // Parameterized constructor
    /*@ public normal_behavior
      @   requires razza != null && razza.length() <= 20 && eta >= 0 && peso >= 0;
      @   ensures this.razza == razza && this.eta == eta && this.peso == peso
      @        && this.pollaio == pollaio;
      @*/
    public Gallina(String razza, int eta, int peso, Pollaio pollaio) {
        this.razza = razza;
        this.eta = eta;
        this.peso = peso;
        this.pollaio = pollaio;
    }

    /*@ public normal_behavior
      @   assignable \nothing;
      @   ensures \result == temperatura || (\result != \result && temperatura != temperatura);
      @*/
    public /*@ pure @*/ float getTemperatura() {
        return temperatura;
    }

    /*@ public normal_behavior
      @   assignable this.temperatura;
      @   ensures this.temperatura == temperatura || (this.temperatura != this.temperatura && temperatura != temperatura);
      @*/
    public void setTemperatura(float temperatura) {
        this.temperatura = temperatura;
    }

    /*@ public normal_behavior
      @   assignable \nothing;
      @   ensures \result == mangime;
      @*/
    public /*@ pure @*/ String getMangime() {
        return mangime;
    }

    /*@ public normal_behavior
      @   assignable this.mangime;
      @   ensures this.mangime == mangime;
      @*/
    public void setMangime(String mangime) {
        this.mangime = mangime;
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
      @   ensures \result == razza;
      @*/
    public /*@ pure @*/ String getRazza() {
        return razza;
    }

    /*@ public normal_behavior
      @   requires razza != null && razza.length() <= 20;
      @   assignable this.razza;
      @   ensures this.razza == razza;
      @*/
    public void setRazza(String razza) {
        this.razza = razza;
    }

    /*@ public normal_behavior
      @   assignable \nothing;
      @   ensures \result == eta;
      @*/
    public /*@ pure @*/ int getEta() {
        return eta;
    }

    /*@ public normal_behavior
      @   requires eta >= 0;
      @   assignable this.eta;
      @   ensures this.eta == eta;
      @*/
    public void setEta(int eta) {
        this.eta = eta;
    }

    /*@ public normal_behavior
      @   assignable \nothing;
      @   ensures \result == peso;
      @*/
    public /*@ pure @*/ int getPeso() {
        return peso;
    }

    /*@ public normal_behavior
      @   requires peso >= 0;
      @   assignable this.peso;
      @   ensures this.peso == peso;
      @*/
    public void setPeso(int peso) {
        this.peso = peso;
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

}