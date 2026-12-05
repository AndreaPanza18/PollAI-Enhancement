package com.example.pollai.utente;

import com.example.pollai.magazzino.Magazzino;
import com.example.pollai.pollaio.Pollaio;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Column;


import java.io.Serial;
import java.io.Serializable;

@Entity
@Table(name = "privato")
//@ nullable_by_default
public class Utente implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private /*@ spec_public @*/ Long id;

    @Column(nullable = false, length = 20)
    private /*@ spec_public @*/ String nome;

    @Column(nullable = false, length = 20)
    private /*@ spec_public @*/ String cognome;

    @Column(nullable = false, length = 20, name = "phone_number")
    private /*@ spec_public @*/ String phone_number;

    @Column
    private /*@ spec_public @*/ Boolean rasvsl;

    @Column(nullable = false, length = 64)
    private /*@ spec_public @*/ String password;

    @Column(unique = true, length = 45, name="p_iva")
    private /*@ spec_public @*/ String pIVA;

    @Column(nullable = false, unique = true, length = 45)
    private /*@ spec_public @*/ String email;

    @OneToOne
    @JoinTable(
            name = "utente_pollaio", // Name of the join table
            joinColumns = @JoinColumn(name = "utente_id"), // Foreign key for User
            inverseJoinColumns = @JoinColumn(name = "pollaio_id") // Foreign key for Pollaio
    )
    private /*@ spec_public @*/ Pollaio pollaio;

    @OneToOne
    @JoinTable(
            name = "utente_magazzino", // Name of the join table
            joinColumns = @JoinColumn(name = "utente_id"), // Foreign key for User
            inverseJoinColumns = @JoinColumn(name = "magazzino_id") // Foreign key for Magazzino
    )
    private /*@ spec_public @*/ Magazzino magazzino;

    // Lunghezze massime dichiarate dallo schema (@Column length)
    //@ public invariant nome == null || nome.length() <= 20;
    //@ public invariant cognome == null || cognome.length() <= 20;
    //@ public invariant phone_number == null || phone_number.length() <= 20;
    //@ public invariant email == null || email.length() <= 45;
    //@ public invariant pIVA == null || pIVA.length() <= 45;
    //@ public invariant password == null || password.length() <= 64;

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
      @   ensures \result == nome;
      @*/
    public /*@ pure @*/ String getNome() {
        return nome;
    }

    /*@ public normal_behavior
      @   requires nome != null && nome.length() <= 20;
      @   assignable this.nome;
      @   ensures this.nome == nome;
      @*/
    public void setNome(String nome) {
        this.nome = nome;
    }

    /*@ public normal_behavior
      @   assignable \nothing;
      @   ensures \result == cognome;
      @*/
    public /*@ pure @*/ String getCognome() {
        return cognome;
    }

    /*@ public normal_behavior
      @   requires cognome != null && cognome.length() <= 20;
      @   assignable this.cognome;
      @   ensures this.cognome == cognome;
      @*/
    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    /*@ public normal_behavior
      @   assignable \nothing;
      @   ensures \result == phone_number;
      @*/
    public /*@ pure @*/ String getPhone_number() {
        return phone_number;
    }

    /*@ public normal_behavior
      @   requires phone_number != null && phone_number.length() <= 20;
      @   assignable this.phone_number;
      @   ensures this.phone_number == phone_number;
      @*/
    public void setPhone_number(String phone_number) {
        this.phone_number = phone_number;
    }

    /*@ public normal_behavior
      @   assignable \nothing;
      @   ensures \result == rasvsl;
      @*/
    public /*@ pure @*/ Boolean getRasvsl() {
        return rasvsl;
    }

    /*@ public normal_behavior
      @   assignable this.rasvsl;
      @   ensures this.rasvsl == rasvsl;
      @*/
    public void setRasvsl(Boolean rasvsl) {
        this.rasvsl = rasvsl;
    }

    /*@ public normal_behavior
      @   assignable \nothing;
      @   ensures \result == pIVA;
      @*/
    public /*@ pure @*/ String getPIVA() {
        return pIVA;
    }

    /*@ public normal_behavior
      @   requires pIVA == null || pIVA.length() <= 45;
      @   assignable this.pIVA;
      @   ensures this.pIVA == pIVA;
      @*/
    public void setPIVA(String pIVA) {
        this.pIVA = pIVA;
    }

    /*@ public normal_behavior
      @   assignable \nothing;
      @   ensures \result == email;
      @*/
    public /*@ pure @*/ String getEmail() {
        return email;
    }

    /*@ public normal_behavior
      @   requires email != null && email.length() <= 45;
      @   assignable this.email;
      @   ensures this.email == email;
      @*/
    public void setEmail(String email) {
        this.email = email;
    }

    /*@ public normal_behavior
      @   assignable \nothing;
      @   ensures \result == password;
      @*/
    public /*@ pure @*/ String getPassword() {
        return password;
    }

    /*@ public normal_behavior
      @   requires password != null && password.length() <= 64;
      @   assignable this.password;
      @   ensures this.password == password;
      @*/
    public void setPassword(String password) {
        this.password = password;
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

    //@ skipesc
    @Override
    public String toString() {
        return "User{" +
                "nome='" + nome + '\'' +
                ", cognome='" + cognome + '\'' +
                ", phone_number='" + phone_number + '\'' +
                ", rasvsl=" + rasvsl +
                ", password='" + password + '\'' +
                ", pIVA='" + pIVA + '\'' +
                ", email='" + email + '\'' +
                '}';
    }

}