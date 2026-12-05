package com.example.pollai.magazzino;

import com.example.pollai.pollaio.Pollaio;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;

import java.io.Serial;
import java.io.Serializable;

@Entity
@Table(name = "farmaco")
//@ nullable_by_default
public class Farmaco implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private /*@ spec_public @*/ Long id;
    private /*@ spec_public @*/ String tipo;
    private /*@ spec_public @*/ int quantita;
    @ManyToOne
    @JoinColumn(name = "magazzino_id")
    private /*@ spec_public @*/ Magazzino magazzino;

    // Una scorta non può mai essere negativa
    //@ public invariant quantita >= 0;

    // Default Constructor (quantita = 0 soddisfa l'invariante)
    public Farmaco() {
    }

    // Constructor with All Fields
    /*@ public normal_behavior
      @   requires quantita >= 0;
      @   ensures this.tipo == tipo && this.quantita == quantita && this.magazzino == magazzino;
      @*/
    public Farmaco( String tipo, int quantita, Magazzino magazzino) {
        this.tipo = tipo;
        this.quantita = quantita;
        this.magazzino = magazzino;
    }

    // Getters (pure) and Setters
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
      @   ensures \result == tipo;
      @*/
    public /*@ pure @*/ String getTipo() {
        return tipo;
    }

    /*@ public normal_behavior
      @   assignable this.tipo;
      @   ensures this.tipo == tipo;
      @*/
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    /*@ public normal_behavior
      @   assignable \nothing;
      @   ensures \result == quantita;
      @*/
    public /*@ pure @*/ int getQuantita() {
        return quantita;
    }

    /*@ public normal_behavior
      @   requires quantita >= 0;
      @   assignable this.quantita;
      @   ensures this.quantita == quantita;
      @*/
    public void setQuantita(int quantita) {
        this.quantita = quantita;
    }

    /*@ public normal_behavior
      @   assignable \nothing;
      @   ensures \result == magazzino;
      @*/
    public /*@ pure @*/ Magazzino getMagazzino() {
        return magazzino;
    }

    /*@ public normal_behavior
      @   assignable this.magazzino;
      @   ensures this.magazzino == m;
      @*/
    public void setMagazzino(Magazzino m) {
        this.magazzino = m;
    }

}