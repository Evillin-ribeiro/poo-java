package org.example.dominio;

public abstract class Moeda {

    protected Double valor;

    public abstract String info();
    public abstract Double converter();

    public Double getValor() {
        return valor;
    }
}
