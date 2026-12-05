package com.example.pollai.pollaio;

import com.example.pollai.produzione.DatiProduzione;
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

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Entity
@Table(name = "pollaio")
//@ nullable_by_default
public class Pollaio implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private /*@ spec_public @*/ Long id;
    private /*@ spec_public @*/ int quantity;

    // Lista inizializzata, con elementi non null; la non-nullità del campo è assunta nei metodi (//@ assume)
    @OneToMany(mappedBy = "pollaio", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private /*@ spec_public @*/ List</*@ non_null @*/ Gallina> galline = new ArrayList<>();

    @OneToOne(mappedBy = "pollaio", cascade = CascadeType.ALL)
    private /*@ spec_public @*/ Utente utente;

    @OneToOne(mappedBy = "pollaio", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private /*@ spec_public @*/ DatiProduzione produzione;

    // Il numero di galline non può essere negativo
    //@ public invariant quantity >= 0;

    public Pollaio() {
    }

    // Il parametro quantity viene ignorato: la quantità è sempre il numero di galline
    /*@ public normal_behavior
      @   ensures this.galline != null && this.quantity == this.galline.size()
      @        && this.utente == utente;
      @*/
    public Pollaio(final int quantity, final /*@ nullable @*/ List</*@ non_null @*/ Gallina> galline, Utente utente) {
        List</*@ non_null @*/ Gallina> lista = galline != null ? galline : new ArrayList<>();
        //@ assume lista.size() >= 0;
        this.galline = lista;
        this.quantity = lista.size();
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
      @   ensures \result == quantity;
      @*/
    public /*@ pure @*/ int getQuantity() {
        return quantity;
    }

    /*@ public normal_behavior
      @   requires quantity >= 0;
      @   assignable this.quantity;
      @   ensures this.quantity == quantity;
      @*/
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /*@ public normal_behavior
      @   assignable \nothing;
      @   ensures \result == galline;
      @*/
    public /*@ pure @*/ List</*@ non_null @*/ Gallina> getGalline() {
        //@ assume galline != null;
        return galline;
    }

    /*@ public normal_behavior
      @   ensures \result != null;
      @*/
    public /*@ pure @*/ Optional<Gallina> getGallinaByid(final long id){
        //@ assume galline != null;
        for (final Gallina g : galline){
          //@ assume \invariant_for(g);
          final Long gid = g.getId();
          if (gid != null && gid.longValue() == id){
              return Optional.of(g);
          }
        }
        return Optional.empty();
    }

    /*@ public normal_behavior
      @   assignable this.galline;
      @   ensures this.galline == galline;
      @*/
    public void setGalline(/*@ non_null @*/ List</*@ non_null @*/ Gallina> galline) {
        this.galline = galline;
    }

    /*@ public behavior
      @   requires gallina != null;
      @   assignable \everything;
      @   ensures gallina.pollaio == this;
      @   signals_only RuntimeException;
      @ also
      @ public exceptional_behavior
      @   requires gallina == null;
      @   assignable \nothing;
      @   signals_only IllegalArgumentException;
      @*/
    public void addGallina(final /*@ nullable @*/ Gallina gallina) {
        if (gallina != null) {
            List</*@ non_null @*/ Gallina> lista = galline;
            //@ assume lista != null;
            lista.add(gallina);
            gallina.setPollaio(this);
            quantity = lista.size();
        } else {
            throw new IllegalArgumentException("La gallina non può essere null");
        }
    }

    /*@ public behavior
      @   assignable \everything;
      @   signals_only RuntimeException;
      @*/
    public void removeGallina(final /*@ nullable @*/ Gallina gallina) {
        List</*@ non_null @*/ Gallina> lista = galline;
        //@ assume lista != null;
        if (gallina != null && lista.contains(gallina)) {
            lista.remove(gallina);
            gallina.setPollaio(null);
            quantity = lista.size();
        } else {
            System.out.println("Gallina non trovata nel pollaio");
        }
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

    /*@ public normal_behavior
      @   assignable \nothing;
      @   ensures \result == produzione;
      @*/
    public /*@ pure @*/ DatiProduzione getProduzione() {
        return produzione;
    }

    /*@ public normal_behavior
      @   assignable this.produzione;
      @   ensures this.produzione == produzione;
      @*/
    public void setProduzione(DatiProduzione produzione) {
        this.produzione = produzione;
    }

}