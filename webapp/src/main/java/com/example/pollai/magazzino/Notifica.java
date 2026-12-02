package com.example.pollai.magazzino;

//@ nullable_by_default
public class Notifica {
    private /*@ spec_public @*/ String avvertimento;

    /*@ public normal_behavior
      @   assignable \nothing;
      @   ensures \result == avvertimento;
      @*/
    public /*@ pure @*/ String getAvvertimento() {
        return avvertimento;
    }

    /*@ public normal_behavior
      @   assignable this.avvertimento;
      @   ensures this.avvertimento == avvertimento;
      @*/
    public void setAvvertimento(String avvertimento) {
        this.avvertimento = avvertimento;
    }

}
